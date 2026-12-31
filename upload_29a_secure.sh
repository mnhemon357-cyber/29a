#!/data/data/com.termux/files/usr/bin/bash
# 29A Cyber Guardian 3.2 — secure source upload + APK release trigger
# No personal access token is embedded, requested, or written into this project.
set -Eeuo pipefail
umask 077

PROJECT="${PROJECT_DIR:-/sdcard/cyber-guardian}"
REPO_URL="https://github.com/mnhemon357-cyber/29a.git"
BRANCH="main"
TAG="v3.2.0"

say() { printf '\n[29A] %s\n' "$*"; }
die() { printf '\n[29A][ERROR] %s\n' "$*" >&2; exit 1; }

command -v git >/dev/null 2>&1 || die "Install git: pkg install git"
command -v gh  >/dev/null 2>&1 || die "Install GitHub CLI: pkg install gh"
[ -d "$PROJECT" ] || die "Project folder not found: $PROJECT"
cd "$PROJECT"

if git rev-parse --is-inside-work-tree >/dev/null 2>&1; then
  git diff --cached --quiet || die "Staged changes exist. Review them before continuing."
else
  git init
fi

cat >> .gitignore <<'EOF'

# Local secrets and build output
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
EOF

if find . -type f -not -path './.git/*' \
  \( -name '.env' -o -name '.env.*' -o -iname '*credentials*.json' \
     -o -iname '*secrets*.json' -o -iname '*.jks' -o -iname '*.keystore' \
     -o -iname '*.p12' -o -iname '*.pfx' -o -iname '*.key' \
     -o -iname '*.pem' -o -name 'id_rsa' -o -name 'id_ed25519' \) \
  -print -quit | grep -q .; then
  die "Potential secret/private-key file found. Remove it before upload."
fi

if grep -RIlE --exclude-dir=.git --exclude='*.jpg' --exclude='*.png' \
  --exclude='*.webp' --exclude='*.zip' --exclude='*.pdf' \
  'gh[pousr]_[A-Za-z0-9]{30,}|BEGIN (RSA |EC |OPENSSH )?PRIVATE KEY' . \
  2>/dev/null | grep -q .; then
  die "Possible token/private key found in project. Remove it before upload."
fi

if ! gh auth status --hostname github.com >/dev/null 2>&1; then
  say "Secure GitHub CLI login (browser/device flow)."
  gh auth login --hostname github.com --git-protocol https --web
fi
gh auth setup-git

git remote get-url origin >/dev/null 2>&1 \
  && git remote set-url origin "$REPO_URL" \
  || git remote add origin "$REPO_URL"
git branch -M "$BRANCH"

say "Reviewing files:"
git status --short
git add -A

if git diff --cached --no-ext-diff --unified=0 |
  grep -Eq 'gh[pousr]_[A-Za-z0-9]{30,}|BEGIN (RSA |EC |OPENSSH )?PRIVATE KEY'; then
  git reset -q
  die "Secret pattern found in staged changes; nothing was committed."
fi

if ! git diff --cached --quiet; then
  git -c user.name="29A Cyber Guardian" \
      -c user.email="29a-cyber-guardian@users.noreply.github.com" \
      commit -m "Release 29A Cyber Guardian 3.2.0"
else
  say "No source changes to commit."
fi

git push -u origin "$BRANCH"

if git ls-remote --tags origin "refs/tags/$TAG" | grep -q .; then
  die "Tag $TAG already exists on GitHub. Use a new version tag rather than overwriting it."
fi

git tag -a "$TAG" -m "29A Cyber Guardian $TAG"
git push origin "$TAG"

say "Source pushed and release build triggered."
printf '\nRepository: https://github.com/mnhemon357-cyber/29a\n'
printf 'Build status: https://github.com/mnhemon357-cyber/29a/actions\n'
printf 'Release page: https://github.com/mnhemon357-cyber/29a/releases/tag/%s\n' "$TAG"
printf '\nThe APK link becomes available after the GitHub Actions job succeeds.\n'
