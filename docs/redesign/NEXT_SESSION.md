# Resume

See the [master checklist](../../TODO.md) and [copyable handoff](HANDOFF.md). Resume at M6.01.01, then M6.02.

Run tests/composited.sh with Quds 2ac774c or later. Both counter windows now share a `ValueNotifier<int>`. Window.redraw flushes pending label changes. Preserve the tests for coalescing, unsubscribed views and cleanup.

Next add per-view text direction and RTL row placement. Test mirrored geometry and hit targets in two views sharing a widget configuration. Then integrate measured text baselines into layout without adding a graphics dependency to buraq_view.
