# Buraq 3.0 Roadmap

## Verified on Linux x86_64 (`buraq-3` branch)
- Core packages (`buraq_geometry`, `buraq_state`, `buraq_runtime`, `buraq_view`, `buraq_graphics`, `buraq_window_linux`, `buraq_wait_linux`).
- All 7 release examples (`service_only`, `headless_worker`, `custom_rendering`, `counter`, `multi_window`, `hybrid_application`, `transparent_window`).
- Pure-Quds CLI (`tools/buraq_cli` v3.0.0), `WidgetTester`, ASan/LSan 0-leak verification, and isolated Xvfb + xcompmgr composited suite.

## Deferred Pending Native Host Verification (`[-]`)
- **M10 / E.04**: Android NativeActivity, translucent activities, `TYPE_APPLICATION_OVERLAY`, and Binder services.
- **Non-Linux Desktop & Web**: Wayland xdg-shell/layer-shell, Windows Direct2D/HWND/named pipes, macOS CoreGraphics/Metal, and browser Canvas 2D/Wasm.
