# Resume

Run tests/composited.sh with Quds ee5b2fd or later. Both counter windows now share a `ValueNotifier<int>`. Window.redraw flushes pending label changes. Preserve the tests for coalescing, unsubscribed views and cleanup.

Next add movement thresholds, drag callbacks and cancellation to the per-view primary pointer path. Exercise native motion on Xvfb. Keep the hit-test result in a named local until Quds cleans up temporary optionals on early return.
