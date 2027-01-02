# Resume

See the [master checklist](../../TODO.md) and [copyable handoff](HANDOFF.md). Resume at M6.03.03.02.

Run tests/composited.sh with Quds 2ac774c or later. Both counter windows now share a `ValueNotifier<int>`. Window.redraw flushes pending label changes. Preserve the tests for coalescing, unsubscribed views and cleanup.

Next add Container and ConstrainedBox composition using the SingleLayout policy in buraq_view. Test intersecting and incompatible constraints, nested intrinsic labels, clipping and narrow layouts. Then cover unbounded axes and overflow before flex. Keep existing baseline and RTL coverage. Check retained layout code size against af910cc.
