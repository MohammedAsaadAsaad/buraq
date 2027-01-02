# Timed animations

Own an AnimationController per animation. Call play with monotonic time
and duration in milliseconds. Paint the initial position immediately.
Use the smallest nonnegative wait_ms result as the event loop timeout.
When every result is -1, block until input. Call advance after waking
and repaint only when it returns true.

Position runs linearly from zero to one, or one to zero with backwards
enabled. Reduced motion and zero duration choose the endpoint immediately.
Missed deadlines coalesce into one update. The default 16 ms interval
is a timer fallback. It does not synchronize with display refresh.
Dispose the controller when its owner goes away.
