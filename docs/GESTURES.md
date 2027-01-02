# Widget taps

Pass `on_tap: ui.Tap(callback)` to a label, row or column. The callback takes
no arguments. See [the counter](../examples/counter/src/main.quds) for one
configuration mounted in two views.

Each Linux window routes primary button events while draining next_event.
A headless test can call pointer_down and pointer_up after layout. Coordinates
are relative to the view. Hit testing visits children in reverse paint order
and falls back to the parent. The deepest matching handler wins.

Release must hit the original mounted element. A new press, resize, unmap,
target removal or disposal cancels the pending tap. Hosts can also call
cancel_pointer. Native input regions still control delivery to the window.
This first version recognizes a single primary pointer and checks endpoints.
