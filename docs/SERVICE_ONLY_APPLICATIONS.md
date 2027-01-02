# Service-Only Applications

Service-only applications use `buraq_runtime` without importing `buraq_view`, `buraq_graphics`, or `buraq_window_linux`.

See [examples/service_only/src/main.quds](../examples/service_only/src/main.quds):
- Release binary size: **26,832 bytes** on Linux x86_64.
- Dynamic dependencies (`ldd`): `libc.so.6` only (zero X11, Cairo, Pango, or GPU libraries).
- Verified under `tests/check.sh --headless` with no `DISPLAY` set.
