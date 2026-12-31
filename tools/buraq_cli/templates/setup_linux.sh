#!/usr/bin/env bash
set -euo pipefail
echo "==> Buraq Linux Environment Setup"
echo "    Recommended packages (Debian/Ubuntu):"
echo "    sudo apt-get install -y build-essential clang lld libx11-dev libgl1-mesa-dev mingw-w64 openjdk-17-jdk-headless"
export BURAQ_HOME="${BURAQ_HOME:-$(pwd)}"
export QUDS_HOME="${QUDS_HOME:-$(dirname "$BURAQ_HOME")/quds}"
export ANDROID_SDK_ROOT="${ANDROID_SDK_ROOT:-/opt/android-sdk}"
export PATH="$QUDS_HOME/build:$BURAQ_HOME/tools/buraq_cli/dist:$PATH"
echo "✓ Buraq Linux environment configured! Run: buraq doctor"
