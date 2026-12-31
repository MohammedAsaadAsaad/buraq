#!/usr/bin/env bash
set -euo pipefail
echo "==> Buraq macOS Environment Setup"
echo "    Recommended packages (Homebrew):"
echo "    brew install llvm mingw-w64 android-commandlinetools"
export BURAQ_HOME="${BURAQ_HOME:-$(pwd)}"
export QUDS_HOME="${QUDS_HOME:-$(dirname "$BURAQ_HOME")/quds}"
export ANDROID_SDK_ROOT="${ANDROID_SDK_ROOT:-$HOME/Library/Android/sdk}"
export PATH="$QUDS_HOME/build:$BURAQ_HOME/tools/buraq_cli/dist:$PATH"
echo "✓ Buraq macOS environment configured! Run: buraq doctor"
