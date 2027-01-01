# ⚡ Buraq (براق)

> **3.0 development** — [Track progress](TODO.md) · [Build and test the new packages](docs/QUICK_START.md). The showcase, published binaries and platform claims below describe the historical framework.

**Buraq** is a standalone, 100% pure-Quds cross-platform GPU UI framework designed for ultra-compact binaries, 60/120 FPS motion, global multi-script typography, and pixel-consistent rendering across **Linux**, **Windows**, **Android**, and **Web (WebAssembly)** from a single application codebase.

---

## Core Architecture (0 C Files, 0 Header Files)

Every package in Buraq is written strictly in Quds and structured for automatic Tree Shaking:

| Package | Responsibility |
|---|---|
| `packages/buraq_core` | Reactive Signals/Store, Built-in Router, Multi-Surface registry (normal/transparent/frameless), Background Services, and Spring physics |
| `packages/buraq_rhi` | Thin pixel-consistent GPU RHI (`GLSL 330 core` / `GLSL 300 es`, top-left logical coordinates, Premultiplied Alpha) routed across `buraq_rhi_desktop`, `buraq_rhi_android`, and `buraq_rhi_wasm` |
| `packages/buraq_paint` | Single-draw-call Instanced SDF GPU batcher (rounded rects, gradients, soft Gaussian shadows, borders, rings) + UTF-8/BiDi/Arabic shaping & embedded multi-script GPU Glyph Atlas (Arabic, Latin, Cyrillic, CJK, UI Symbols) |
| `packages/buraq_layout` | Declarative Retained Widget Tree (`Measure -> Layout -> HitTest -> Paint`) with zero-allocation UTF-8 arena, 2-pass Flexbox (`col`, `row`, `card`), automatic global RTL/LTR mirroring, Spring-animated controls, and adaptive Dark/Light themes |
| `packages/buraq_platform_linux` | Pure-Quds X11 + dynamic GLX (`libGL.so.1` via `std/dynlib`) host |
| `packages/buraq_platform_windows` | Pure-Quds Win32 + dynamic WGL (`opengl32.dll` via `std/dynlib`) host |
| `packages/buraq_platform_android` | Pure-Quds `ANativeActivity` + EGL 1.4 + OpenGL ES 3.0 + `ALooper` touch + `pthread` render loop (zero DEX bytecode) |
| `packages/buraq_platform_wasm` | Pure-Quds WebAssembly (`wasm32`) + WebGL 2.0 host |
| `packages/buraq` | Unified umbrella facade (`use buraq as ui`) routing the right platform backend automatically by `--target` |

> Optional hardware/device capabilities (camera, audio, GPS, notifications, file picker) remain external third-party packages so core Buraq binaries stay minimal.

---

## Verified Showcase Builds (`examples/buraq_showcase`)

One single `src/main.quds` compiled with zero platform conditionals:

| Platform | Target / Backend | Release Artifact Size | Verification |
|---|---|---|---|
| **Web (Wasm32)** | WebAssembly + WebGL 2.0 | **211 KB** (**57.7 KB** gzipped) | Live browser WebGL 2.0 (`1` draw call, `896 KB` heap, live RTL↔LTR toggle, 0 errors) |
| **Linux x86_64** | X11 + OpenGL 3.3 Core | **242 KB** | Live Xvfb + Mesa OpenGL 3.3 visual captures (Arabic RTL Dark, English LTR Light, Multi-Script Page) |
| **Android (APK)** | `arm64-v8a` + `x86_64` · GLES 3.0 | **557 KB** (dual-ABI signed) | NDK 27 `readelf` (`ANativeActivity_onCreate`, 16 KB `0x4000` alignment), `aapt2`, `zipalign -c -P 16 4`, `apksigner verify` (v2+v3) |
| **Windows x86_64** | Win32 + OpenGL 3.3 Core | **973 KB** | Live Wine + Mesa OpenGL 3.3 visual capture matching Linux pixel-for-pixel |

---

## Building All 4 Platforms

```bash
cd examples/buraq_showcase
./build_all.sh
```

Or build an individual target:

```bash
# Linux
quds build src/main.quds --release -o dist/buraq_showcase

# Windows
quds build src/main.quds --release --target windows-x86_64 -o dist/buraq_showcase.exe

# WebAssembly (Wasm32)
quds build src/main.quds --release --no-main --target wasm32 -o platforms/web/buraq_showcase.wasm

# Android shared library (arm64-v8a)
quds build src/main.quds --release --shared --target android-aarch64 -o libburaq_showcase.so
```
