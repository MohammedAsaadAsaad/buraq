# Application Modes

Buraq 3.0 models execution modes with the `ApplicationMode` enum in `buraq_runtime`:

- `console`, `worker`, `headless`, `service`: zero display or graphics dependencies (`service_only` links only `libc.so.6`, 26,832 bytes).
- `gui`: single-window desktop application (`examples/counter`).
- `multi_window`: multiple independent X11 windows sharing reactive state (`examples/multi_window`).
- `hybrid`: long-lived background service + optional windows that can close and reopen (`examples/hybrid_application`).
- `overlay`: transparent ARGB window with native click-through input regions (`examples/transparent_window`).
