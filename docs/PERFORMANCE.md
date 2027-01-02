# Performance

- Use `VirtualListViewport` for 100,000+ item lists so mounted element counts remain bounded.
- Use `RepaintBoundary` and `PictureCache` to isolate static subtrees.
- Use `FramePipeline` coalescing and hidden-surface suppression to avoid wasted work.
- Release builds strip unused packages via DCE (`service_only` = 26,832 bytes).
