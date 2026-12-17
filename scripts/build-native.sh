#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/../native"
cargo test --workspace
if command -v cargo-ndk >/dev/null 2>&1; then
  cargo ndk -t arm64-v8a -t armeabi-v7a -t x86_64 -o ../native/android/src/main/jniLibs build --release -p jni-bridge
else
  cargo build --release -p jni-bridge
  echo "cargo-ndk not installed; built host library only."
fi
