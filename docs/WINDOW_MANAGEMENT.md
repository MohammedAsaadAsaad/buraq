# Window Management

`WindowManager` in `buraq_view` manages `WindowDescriptor` entries using `WindowRole`, `WindowState`, and `InputRegionPolicy` enums, with generation increments on close so stale callbacks are rejected. On Linux, `buraq_window_linux` maps windows to native X11 handles.
