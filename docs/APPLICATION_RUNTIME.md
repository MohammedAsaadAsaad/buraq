# Application Runtime

`buraq_runtime` manages application startup, service dependency graphs, timers, workers, IPC channels, plugins, and bounded caches without importing any UI or graphics packages.

- `Application`: registers `Service` instances, resolves dependency order, detects cycles, rolls back partial starts, and shuts down in reverse dependency order.
- `AppConfig` + `ApplicationMode` + `ExitPolicy`: controls when an app exits (`explicit_exit`, `last_window`, `active_service`, `all_work_complete`).
- `TaskScheduler`: monotonic `one_shot` and `periodic` timers with bounded work per turn and `nearest_deadline()`.
