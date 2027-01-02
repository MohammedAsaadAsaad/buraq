# Resume

See the [master checklist](../../TODO.md) and [copyable handoff](HANDOFF.md). Resume at M6.02.01.

Run tests/composited.sh with Quds 2ac774c or later. Both counter windows now share a `ValueNotifier<int>`. Window.redraw flushes pending label changes. Preserve the tests for coalescing, unsubscribed views and cleanup.

Next add an injectable text measurer for baseline rows. Keep Pango in the window adapter. Check cached measurements and fixed-label paint-only updates.
