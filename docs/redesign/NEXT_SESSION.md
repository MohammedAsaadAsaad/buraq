# Resume

See the [master checklist](../../TODO.md) and [copyable handoff](HANDOFF.md). Resume at M6.03.02.

Run tests/composited.sh with Quds 2ac774c or later. Both counter windows now share a `ValueNotifier<int>`. Window.redraw flushes pending label changes. Preserve the tests for coalescing, unsubscribed views and cleanup.

Next isolate relayout to changed baseline rows. Track per-box layout counts and verify untouched siblings under reactive updates. Invalidate caches on resize, direction, text revision and configuration changes. Propagate the first available baseline and report overflows.
