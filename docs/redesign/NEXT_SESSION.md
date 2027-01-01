# Resume

Run tests/composited.sh with Quds ee5b2fd or later. Both counter windows now share a `ValueNotifier<int>`. Window.redraw flushes pending label changes. Preserve the tests for coalescing, unsubscribed views and cleanup.

Move the window-level counter click logic into widget hit testing. Traverse children in reverse paint order, track press identity through release, cancel on unmount and test independent windows. Add gesture tests before expanding into animation. Track static widget size overhead in the binary baseline.
