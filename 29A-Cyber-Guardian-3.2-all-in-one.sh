#!/data/data/com.termux/files/usr/bin/bash
# 29A Cyber Guardian 3.2.0 — one-run Termux upload, tag, build trigger, APK download
# Token is read silently and used only in memory; it is never saved in the repository.
set -Eeuo pipefail
umask 077

PROJECT="${PROJECT_DIR:-/sdcard/cyber-guardian}"
REPO_URL="https://github.com/mnhemon357-cyber/29a.git"
REPO="mnhemon357-cyber/29a"
BRANCH="main"
TAG="v3.2.0"
APK_NAME="29A-Cyber-Guardian-${TAG}.apk"
APK_URL="https://github.com/${REPO}/releases/download/${TAG}/${APK_NAME}"

say(){ printf '\n[29A] %s\n' "$*"; }
die(){ printf '\n[29A][ERROR] %s\n' "$*" >&2; exit 1; }

for c in git base64 grep find; do command -v "$c" >/dev/null 2>&1 || die "Missing $c. Install with: pkg install git coreutils grep findutils"; done
[ -d "$PROJECT" ] || die "Project folder not found: $PROJECT"
cd "$PROJECT"

# Android shared storage reports ownership differently; trust only this exact project path.
git config --global --add safe.directory "$PROJECT" 2>/dev/null || true

# Never upload common credential/private-key files.
if find . -type f -not -path './.git/*' \
  \( -name '.env' -o -name '.env.*' -o -iname '*credentials*.json' \
     -o -iname '*secrets*.json' -o -iname '*.jks' -o -iname '*.keystore' \
     -o -iname '*.p12' -o -iname '*.pfx' -o -iname '*.key' \
     -o -iname '*.pem' -o -name 'id_rsa' -o -name 'id_ed25519' \) \
  -print -quit | grep -q .; then
  die "Potential secret/private-key file found. Remove it before uploading."
fi
if grep -RIlE --exclude-dir=.git --exclude='*.jpg' --exclude='*.png' \
  --exclude='*.webp' --exclude='*.zip' --exclude='*.pdf' \
  'gh[pousr]_[A-Za-z0-9]{30,}|BEGIN (RSA |EC |OPENSSH )?PRIVATE KEY' . 2>/dev/null | grep -q .; then
  die "Possible GitHub token/private-key text found in project. Remove it before uploading."
fi

if ! git rev-parse --is-inside-work-tree >/dev/null 2>&1; then git init; fi

cat >> .gitignore <<'GITIGNORE'

# 29A local credentials and generated build files
.env
.env.*
*.token
*token*.txt
credentials.json
secrets.json
*.jks
*.keystore
*.p12
*.pfx
*.key
*.pem
id_rsa
id_ed25519
local.properties
.gradle/
build/
app/build/
GITIGNORE

# Ensure remote exists and points to the requested repository.
if git remote get-url origin >/dev/null 2>&1; then
  git remote set-url origin "$REPO_URL"
else
  git remote add origin "$REPO_URL"
fi

# Set local identity only; this does not change the user's global identity.
git config user.name "29A Cyber Guardian"
git config user.email "29a-cyber-guardian@users.noreply.github.com"

say "Reviewing source files..."
git status --short
git add -A
if git diff --cached --no-ext-diff --unified=0 | grep -Eq 'gh[pousr]_[A-Za-z0-9]{30,}|BEGIN (RSA |EC |OPENSSH )?PRIVATE KEY'; then
  git reset -q
  die "Secret detected in staged changes; nothing was committed."
fi
if ! git diff --cached --quiet; then
  git commit -m "Release 29A Cyber Guardian 3.2.0"
else
  say "No uncommitted source changes found."
fi

# Ask for a fresh PAT locally. Required scope: Contents read/write for this repository.
# Do not paste the token into the shell command line or chat.
read -rsp "Paste a NEW GitHub token (hidden; repo Contents read/write): " GH_TOKEN
printf '\n'
[ -n "$GH_TOKEN" ] || die "Empty token."
AUTH="Authorization: Basic $(printf 'x-access-token:%s' "$GH_TOKEN" | base64 | tr -d '\n')"

cleanup(){ unset GH_TOKEN AUTH; }
trap cleanup EXIT INT TERM

say "Checking GitHub access and pushing source to $BRANCH..."
# Test authenticated repository access before pushing.
git -c credential.helper= -c http.extraheader="$AUTH" ls-remote "$REPO_URL" >/dev/null \
  || die "GitHub authentication/repository access failed. Check token and repository Contents permission."

# If the remote main branch already exists, refuse an unsafe overwrite; user can inspect/merge first.
REMOTE_MAIN="$(git -c credential.helper= -c http.extraheader="$AUTH" ls-remote --heads "$REPO_URL" "$BRANCH" | awk 'NR==1{print $1}')"
if [ -n "$REMOTE_MAIN" ]; then
  LOCAL_BASE="$(git rev-parse --verify HEAD 2>/dev/null || true)"
  if [ -n "$LOCAL_BASE" ] && ! git -c credential.helper= -c http.extraheader="$AUTH" fetch -q origin "$BRANCH"; then
    die "Could not fetch existing main branch."
  fi
  if ! git merge-base HEAD FETCH_HEAD >/dev/null 2>&1; then
    die "Remote main has unrelated history. No force-push was attempted. Share this error for a safe merge plan."
  fi
fi

git branch -M "$BRANCH"
git -c credential.helper= -c http.extraheader="$AUTH" push -u origin "$BRANCH"

say "Checking release tag $TAG..."
REMOTE_TAG="$(git -c credential.helper= -c http.extraheader="$AUTH" ls-remote --tags origin "refs/tags/$TAG" | awk 'NR==1{print $1}')"
if [ -z "$REMOTE_TAG" ]; then
  git tag -a "$TAG" -m "29A Cyber Guardian $TAG" 2>/dev/null || true
  git -c credential.helper= -c http.extraheader="$AUTH" push origin "$TAG"
else
  say "Tag $TAG already exists remotely; it was not overwritten."
fi

cleanup
trap - EXIT INT TERM
say "Upload complete. GitHub Actions should now build the APK."
printf '\nRepository: https://github.com/%s\n' "$REPO"
printf 'Build status: https://github.com/%s/actions\n' "$REPO"
printf 'Release page: https://github.com/%s/releases/tag/%s\n' "$REPO" "$TAG"
printf 'APK direct link (available after successful build): %s\n' "$APK_URL"
printf '\nTo download later in Termux after the release appears:\n'
printf 'gh release download %s -R %s -p "*.apk" -D "$PROJECT"\n' "$TAG" "$REPO"
printf '\nNo force-push was used. Token was not saved in the project.\n'
