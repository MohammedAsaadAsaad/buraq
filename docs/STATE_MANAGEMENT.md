# Observable integers

Import buraq_state directly from service or UI code. IntNotifier(initial) owns the current integer. Read current and write through set(next). Direct field writes bypass notification. Use a single owner thread.

subscribe(callback) returns a positive ID or zero after disposal. Retain the ID and call cancel(id) on the same source to release the callback. Break capture cycles by cancelling or disposing. Equal writes and writes after disposal return false.

Callbacks receive the latest state synchronously in registration order. Cancellation immediately suppresses pending calls. New listeners enter the next dispatch, including a nested set. Avoid unconditional recursive writes. Disposal during dispatch suppresses remaining calls and releases all listeners when the outermost callback returns.
