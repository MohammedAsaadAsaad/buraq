# Hosted service contract

Register named services before startup with positive millisecond periods and a list of prerequisites. Application resolves the whole graph before START. Missing names and cycles reject startup. A failed START rolls back successfully started services in reverse order. A failing handler must release any partial initialization it owns.

Return zero on success. On TICK, DONE requests individual termination and EXIT shuts down the group. Completing a prerequisite while dependents run fails the group. Other nonzero results fail the application. STOP runs once per active service. Avoid reentrant dispatch and handle lifecycle changes outside callbacks.

Use run for blocking timer execution or call start and pump with monotonic milliseconds. Negative delay means finished. Late ticks coalesce. Blocking sleep has no external wake descriptor yet. Calls belong on one owner thread.
