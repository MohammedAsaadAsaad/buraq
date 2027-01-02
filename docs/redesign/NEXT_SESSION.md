# Resume

Run tests/composited.sh with Quds 2ac774c or later. Both counter windows now share a `ValueNotifier<int>`. Window.redraw flushes pending label changes. Preserve the tests for coalescing, unsubscribed views and cleanup.

Add deterministic frame timing and reduced motion for a fullscreen version of examples/transparent_window. Keep idle windows asleep and verify X Shape bounds during animation. The existing example is windowed. Run tests/composited.sh on a private display.
