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

## Drag recognition

A widget may also set `on_drag: ui.Drag(update, finish)`. The view tracks
one primary pointer. Motion beyond six view units from the press cancels
tap recognition until the next press. A release beyond that radius without
an intervening motion event also suppresses the tap.

After crossing the threshold, each motion calls update with the horizontal
and vertical displacement from the original press, even outside the widget.
Returning to the origin keeps the drag active. The finish callback receives
false on release or true on cancellation. Keep the same Drag instance across
rebuilds to preserve an active gesture. Removing the widget or replacing the
handler cancels it. The deepest interactive target owns both recognizers.
An ancestor cannot compete for a child's drag yet.
