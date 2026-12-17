#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."

if [ "$#" -lt 2 ]; then
  echo "Usage: $0 <versionName> <versionCode>"
  exit 1
fi

VERSION_NAME="$1"
VERSION_CODE="$2"

python3 - "$VERSION_NAME" "$VERSION_CODE" <<'PY'
import json, pathlib, re, sys
name, code = sys.argv[1], int(sys.argv[2])
root = pathlib.Path(".")
version = json.loads((root / "version.json").read_text())
version["versionName"] = name
version["versionCode"] = code
version["releaseNotes"] = [f"Release {name}"]
(root / "version.json").write_text(json.dumps(version, indent=2) + "\n")
(root / "app/src/main/assets/version.json").parent.mkdir(parents=True, exist_ok=True)
(root / "app/src/main/assets/version.json").write_text(json.dumps(version, indent=2) + "\n")

gradle_file = root / "app/build.gradle.kts"
text = gradle_file.read_text()
text = re.sub(r'versionCode\s*=\s*\d+', f'versionCode = {code}', text)
text = re.sub(r'versionName\s*=\s*"[^"]+"', f'versionName = "{name}"', text)
gradle_file.write_text(text)
PY

echo "Updated version to $VERSION_NAME ($VERSION_CODE)"
