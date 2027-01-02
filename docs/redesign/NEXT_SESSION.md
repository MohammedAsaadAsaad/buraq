# Resume

Run tests/composited.sh with Quds 2ac774c or later. Both counter windows now share a `ValueNotifier<int>`. Window.redraw flushes pending label changes. Preserve the tests for coalescing, unsubscribed views and cleanup.

Next implement bounded painting for text and native Pango measurements. Exercise long Arabic and English labels inside small placements, confirm no spill into transparent regions and preserve existing input tests.
