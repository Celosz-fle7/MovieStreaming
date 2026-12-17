#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
./gradlew :platform:tv:assembleDebug :app:assembleDebug "$@"
echo "TV module built. App manifest declares LEANBACK_LAUNCHER for TV."
