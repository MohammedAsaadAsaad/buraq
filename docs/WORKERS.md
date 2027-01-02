# Workers

`WorkerPool` in `buraq_runtime` provides bounded queues (`max_queue`), backpressure (`JobStatus.rejected`), cancellation (`cancel(id)`), and generation staleness checks (`is_stale(ticket)` / `reset_generation()`).
