# Background Services

Register services with `Application.register(Service(name, period_ms, handler, deps))`:
- `ServiceEvent`: `start`, `tick`, `stop` (`enum`).
- `ServiceStatus`: `ok`, `done`, `exit`, `failed` (`enum`).
- Dependencies start before dependents, failures trigger rollback of already-started services, and shutdown runs in reverse dependency order.
