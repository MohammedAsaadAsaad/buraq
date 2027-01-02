# Resume

Run tests/composited.sh with Quds ee5b2fd or later. Both counter windows now share a `ValueNotifier<int>`. Window.redraw flushes pending label changes. Preserve the tests for coalescing, unsubscribed views and cleanup.

Fix Quds temporary optional cleanup on early return. Then integrate ui.Drag into a transparent floating control and update its native input region on motion.
