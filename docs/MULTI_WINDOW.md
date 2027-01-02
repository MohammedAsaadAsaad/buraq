# Multi-Window

Multiple independent X11 windows can run in one process, each with its own `View`, layout, focus, and redraw cycle, while sharing `ValueNotifier<T>` state.

See [examples/multi_window/src/main.quds](../examples/multi_window/src/main.quds) (84,176 bytes, verified in `tests/composited.sh`).
