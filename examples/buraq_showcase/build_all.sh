#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

QUDS_HOME="${QUDS_HOME:-/home/antigravity/MohammedAsaadAsaad/quds}"
QUDS_BIN="${QUDS_BIN:-$QUDS_HOME/build/quds}"
export QUDS_HOME

ANDROID_SDK="${ANDROID_SDK:-/opt/android-sdk}"
BUILD_TOOLS="${BUILD_TOOLS:-$ANDROID_SDK/build-tools/35.0.0}"
ANDROID_JAR="${ANDROID_JAR:-$ANDROID_SDK/platforms/android-35/android.jar}"

mkdir -p dist platforms/web build_apk/lib/arm64-v8a build_apk/lib/x86_64

echo "==> [1/4] Building Linux x86_64 native binary..."
"$QUDS_BIN" build src/main.quds --release --no-cache -o dist/buraq_showcase

echo "==> [2/4] Building Windows x86_64 native executable..."
"$QUDS_BIN" build src/main.quds --release --no-cache --target windows-x86_64 -o dist/buraq_showcase.exe

echo "==> [3/4] Building WebAssembly (wasm32) browser module..."
"$QUDS_BIN" build src/main.quds --release --no-cache --no-main --target wasm32 -o platforms/web/buraq_showcase.wasm
cp platforms/web/buraq_showcase.wasm dist/buraq_showcase.wasm

echo "==> [4/4] Building Android dual-ABI (arm64-v8a + x86_64) 16 KB-aligned signed APK..."
"$QUDS_BIN" build src/main.quds --release --no-cache --shared --target android-aarch64 -o build_apk/lib/arm64-v8a/libburaq_showcase.so
"$QUDS_BIN" build src/main.quds --release --no-cache --shared --target android-x86_64  -o build_apk/lib/x86_64/libburaq_showcase.so

"$BUILD_TOOLS/aapt2" compile --dir platforms/android/res -o build_apk/res.zip
"$BUILD_TOOLS/aapt2" link \
  -o build_apk/unaligned.apk \
  -I "$ANDROID_JAR" \
  --manifest platforms/android/AndroidManifest.xml \
  --min-sdk-version 24 \
  --target-sdk-version 35 \
  build_apk/res.zip

# Store native .so uncompressed (-0) so Android 15/16 mmap works cleanly with 16 KB alignment
(cd build_apk && zip -0 -r unaligned.apk lib/arm64-v8a/libburaq_showcase.so lib/x86_64/libburaq_showcase.so >/dev/null)

"$BUILD_TOOLS/zipalign" -f -P 16 4 build_apk/unaligned.apk build_apk/aligned.apk

KEYSTORE="build_apk/buraq_debug.keystore"
if [ ! -f "$KEYSTORE" ]; then
  keytool -genkeypair -v -keystore "$KEYSTORE" -storepass android -keypass android \
    -alias buraqdebug -keyalg RSA -keysize 2048 -validity 10000 \
    -dname "CN=Buraq Debug,O=Quds,C=PS" >/dev/null 2>&1
fi

"$BUILD_TOOLS/apksigner" sign \
  --ks "$KEYSTORE" \
  --ks-pass pass:android \
  --key-pass pass:android \
  --ks-key-alias buraqdebug \
  --out dist/buraq_showcase.apk \
  build_apk/aligned.apk

echo ""
echo "=== Buraq Showcase 4-Platform Build Artifacts ==="
ls -lh dist/buraq_showcase dist/buraq_showcase.exe dist/buraq_showcase.wasm dist/buraq_showcase.apk
