# Platform Capabilities

| Target | Status | Notes |
| --- | --- | --- |
| Linux x86_64 (Headless / Service) | Verified | `libc.so.6` only, 26,832 B (`service_only`), ASan/LSan 0 leaks |
| Linux x86_64 (X11 + Cairo/Pango) | Verified | Multi-window, alpha compositing, native click-through (`tests/composited.sh`) |
| Wayland / Windows / Android / Web / macOS | Deferred `[-]` | Not claimed without native host runtime verification |
