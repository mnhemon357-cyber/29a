#!/usr/bin/env bash
set -euo pipefail
BASE="$(cd "$(dirname "$0")" && pwd)"
CERT="$BASE/cyber_guardian_root_ca.pem"

if ! command -v openssl >/dev/null 2>&1; then
    echo "OpenSSL not installed."
    exit 1
fi

if [[ ! -f "$CERT" ]]; then
    echo "CA certificate not found."
    exit 1
fi

echo "=== CYBER GUARDIAN AUDIT ==="
openssl verify -CAfile "$CERT" "$CERT"
openssl x509 -in "$CERT" -noout -fingerprint -sha256
openssl x509 -in "$CERT" -noout -subject -issuer -dates
openssl x509 -in "$CERT" -noout -ext basicConstraints
openssl x509 -in "$CERT" -noout -ext keyUsage

if openssl x509 -in "$CERT" -checkend 0 -noout; then
    echo "[OK] Not expired."
else
    echo "[ERROR] Expired or invalid."
    exit 1
fi

echo "=== AUDIT COMPLETE ==="
