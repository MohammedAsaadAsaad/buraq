# Sizing a view

Build the widget tree first. The Linux host supplies a text measurer.
Headless views with natural text sizes need a [measurement provider](TEXT_AND_TYPOGRAPHY.md).
After reactive writes, flush pending label changes before querying the current render tree.

Call `view.compute_dry_layout(limit)` with valid BoxConstraints to get
the desired slot size without moving boxes, modifying the measurement
cache, consuming pending changes or incrementing the view layout count.
Tight constraints determine the result directly. For a loose query the
current equal-slot model uses the following rules.

- A placement requests its size plus its horizontal and vertical offsets.
- Unplaced labels use natural text metrics. An empty box needs no space.
- Rows need the widest child times the child count. Columns need the
  tallest child times the child count. The other dimension uses the maximum.
- Baseline rows use maximum ascent plus maximum descent for height.

The result is constrained to the supplied limits. For example, a column
containing a 40 by 20 row and a placement occupying 50 by 22 requests
50 by 44. It can still overflow when assigned less space.

Call `view.layout(width, height)` to commit a finite size. Each render box
resolves its placement in perform_resize and positions children in
perform_layout. A baseline row depends on its children's metrics and sets
their parent_uses_size flag. Ordinary equal slots depend only on parent
geometry and child count. Intrinsic queries are separate from this live
dependency tracking.

These rules apply to the current label, row and column types. Flexible
children and line wrapping require additional measurement policies.

## Reactive layout boundaries

An aligned row has a slot assigned by its parent. When a reactive label
changes ascent or descent, its view queues the row once, even if several
labels change. The next layout reuses the row's existing bounds. A resize,
rebuild, direction switch or measurement revision takes precedence and
performs full layout. Replacement and disposal clear obsolete work.

Inspect `box.layout_count` for actual passes on a particular box.
`box.first_baseline()` returns the offset to the first measured baseline in
logical child order, or -1 if none is measured. `box.max_overflow()` reports
the largest vertical baseline shortfall in the subtree. These queries walk
the current boxes on demand. Fixed labels have no measured baseline.
This optimization limits layout work. X11 still paints the entire window.
