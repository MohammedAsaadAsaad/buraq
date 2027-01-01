# Observable values

Import buraq_state directly from service or UI code. `ValueNotifier<T>(initial)` holds a value of type T. Choose a type that supports equality. Assigning the notifier shares its identity and subscriptions. Read current and write through set(next). Direct field writes bypass notification. Use a single owner thread.

`subscribe(callback)` with a `(T) -> void` callback returns a positive ID or zero after disposal. Retain the ID and call cancel(id) on the same source to release the callback. Break capture cycles by cancelling or disposing. Equal writes and writes after disposal return false.

Callbacks receive the latest state synchronously in registration order. Cancellation immediately suppresses pending calls. New listeners enter the next dispatch, including a nested set. Avoid unconditional recursive writes. Disposal during dispatch suppresses remaining calls and releases all listeners when the outermost callback returns.

## Reactive labels

Use `ui.bind<T>` to convert a typed value to label text. The same row can
contain bindings with different value types. For example, with buraq_state
imported as state and buraq_view as ui, use these lines inside main.

```quds
  title = state.ValueNotifier<String>("first")
  name = ui.Widget(ui.LABEL, "count", source: ui.bind<String>(title, (s: String) -> String => "[{s}]"))
```

Each mounted label subscribes independently and reads the initial value immediately.
Keep the formatter pure. It runs synchronously for every change, even when several
writes produce a single paint. The widget text is a prefix for the formatted result. Reconciliation cancels the old subscription before binding the new configuration. Disposed sources cannot be mounted.

The label queues only its latest value. Window.redraw drains this queue before painting. Fixed-size labels keep their layout and siblings keep their configuration. The window still paints its full surface. Standalone views must call flush_changes before inspecting updated boxes and dispose when finished. Window.close does this cleanup automatically. The notifier does not wake a sleeping event loop by itself. Send worker results to the owner thread before changing the notifier.
