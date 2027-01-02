# Binary Size (Linux x86_64 `--release`)

| Example | Size (bytes) | Notes |
| --- | --- | --- |
| `headless_worker` | 18,560 | No graphics/UI |
| `custom_rendering` | 18,640 | Offscreen Cairo/Pango |
| `service_only` | 26,832 | `libc.so.6` only (`ldd` verified) |
| `multi_window` | 84,176 | Multiple X11 windows |
| `counter` | 92,368 | Single X11 window |
| `transparent_window` | 92,368 | ARGB alpha + native click-through |
| `hybrid_application` | 100,560 | Background service + X11 window |
