#!/data/data/com.termux/files/usr/bin/bash
set -Eeuo pipefail

REPO="mnhemon357-cyber/29a"
TAG="v3.2.0"
OUT="/sdcard/Download/29A-Cyber-Guardian"

mkdir -p "$OUT"

echo "===================================="
echo "  29A CYBER GUARDIAN RELEASE MANAGER"
echo "===================================="

for cmd in gh git; do
    command -v "$cmd" >/dev/null ||
    { echo "Missing $cmd. Run: pkg install gh git"; exit 1; }
done

if ! gh auth status >/dev/null 2>&1; then
    echo "GitHub login required"
    gh auth login --hostname github.com --git-protocol https --web
fi

echo
echo "[1] Checking GitHub repository..."
gh repo view "$REPO" >/dev/null

echo "[2] Checking recent builds..."
gh run list --repo "$REPO" --limit 10

echo
echo "[3] Checking v3.2.0 release..."

if gh release view "$TAG" --repo "$REPO" >/dev/null 2>&1; then
    gh release view "$TAG" --repo "$REPO"
    echo
    echo "[4] Downloading release APK assets..."
    gh release download "$TAG" \
      --repo "$REPO" \
      --dir "$OUT" \
      --pattern '*.apk' || true
else
    echo "Release not published yet."
fi

echo
echo "[5] Checking latest workflow..."
RUN_ID=$(gh run list --repo "$REPO" \
    --limit 1 --json databaseId \
    --jq '.[0].databaseId // empty')

if [ -n "$RUN_ID" ]; then
    gh run view "$RUN_ID" --repo "$REPO"
    echo
    echo "Downloading workflow APK artifacts..."
    gh run download "$RUN_ID" \
      --repo "$REPO" \
      --dir "$OUT" || true
fi

echo
echo "===================================="
echo "DOWNLOAD DIRECTORY:"
echo "$OUT"
echo "===================================="

find "$OUT" -type f -print

echo
echo "Release page:"
echo "https://github.com/$REPO/releases"
