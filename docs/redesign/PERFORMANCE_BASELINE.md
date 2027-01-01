# Measurement limits

Example timers use intentional waits, making their wall time unsuitable for startup comparisons. No frame rate or idle CPU claims yet. Measure time to first callback and first present separately with a monotonic clock, then sample process CPU and RSS during idle and active intervals. Record backend, display dimensions and hardware with percentiles.
