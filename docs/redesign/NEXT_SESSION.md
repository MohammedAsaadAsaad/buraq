# Resume

See the [master checklist](../../TODO.md) and [copyable handoff](HANDOFF.md). Resume at M6.03.01.

Run tests/composited.sh with Quds 2ac774c or later. Both counter windows now share a `ValueNotifier<int>`. Window.redraw flushes pending label changes. Preserve the tests for coalescing, unsubscribed views and cleanup.

Next separate dry measurement from positioned layout. Cover nested rows and columns, directional placements, baseline rows and parent size dependencies. Track the retained baseline code in fixed-only binaries. Avoid a second tree.
