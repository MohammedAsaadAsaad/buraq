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

## Single-child composition

Use the buraq_view helpers on any widget. For example, the following
builds a centered control with a 40 by 20 child and asymmetric padding.

```quds
  box = ui.sized_box(button, 40.0, 20.0)
  padded = ui.padding(box, ui.Insets(10.0, 4.0, 5.0, 6.0))
  panel = ui.center(padded)
```

Insets are physical left, top, right and bottom distances. Padding reduces
the available slot without producing negative sizes. The sized box takes
at most its available space. Alignment measures the child's natural size
and places it in the remaining space. A horizontal or vertical factor of
-1 places the child at the near edge, 0 centers it and 1 selects the far edge.
For bottom start, use `ui.align(box, -1.0, 1.0, directional: true)`.
Only directional horizontal alignment flips in RTL.

A headless view needs a measurer when alignment depends on the natural
size of a nonempty or reactive label. A fixed-size wrapper stops that
dependency. Invalid dimensions, negative insets and factors outside
the supported range are rejected during build.

Use `ui.constrained_box(child, limits)` to enforce additional `BoxConstraints`
against the parent's available space. Nested constraints intersect cleanly via
`BoxConstraints.enforce`, clamping incompatible limits to the parent bounds.
`ui.container(...)` composes optional padding, alignment, background fill,
constraints/width/height, and outer margin without mutating its child widget.

Use `ui.unconstrained_box(child, constrain_axis: ...)` to give a child unbounded
constraints on one or both axes (`geo.UNBOUNDED`), reporting any excess via
`box.max_overflow()`. `ui.limited_box(child, max_width, max_height)` applies its
limits only along incoming unbounded axes and passes bounded axes through.
`ui.overflow_box(child, limits)` passes its own constraints to its child without
clamping to the parent bounds.

## Flex layout

Use `ui.flex_row(children, main_align:, cross_align:, main_size:)` and
`ui.flex_column(children, main_align:, cross_align:, main_size:, reverse:)` for
two-pass flex layout. Non-flex children are measured first; remaining main-axis
space is distributed among `ui.flexible(child, flex:, fit:)`,
`ui.expanded(child, flex:)` (`FIT_TIGHT`), and `ui.spacer(flex:)` children.
Main-axis distribution supports `MAIN_START`, `MAIN_END`, `MAIN_CENTER`,
`MAIN_SPACE_BETWEEN`, `MAIN_SPACE_AROUND`, and `MAIN_SPACE_EVENLY`. Cross-axis
alignment supports `CROSS_START`, `CROSS_END`, `CROSS_CENTER`, and
`CROSS_STRETCH`. Horizontal flex rows mirror in RTL; vertical flex columns
support `reverse: true`. Flex children in an unbounded main axis panic.

## Multi-child and ratio wrappers

- `ui.aspect_ratio(child, ratio)` sizes to the largest rectangle matching `width / height = ratio` inside the available bounds.
- `ui.fractionally_sized_box(child, width_factor:, height_factor:, align_x:, align_y:, directional:)` sizes to a fraction of the parent's bounds.
- `ui.fitted_box(child, fit:, align_x:, align_y:, directional:)` scales a child to fit its slot using `BOX_FIT_CONTAIN`, `BOX_FIT_COVER`, `BOX_FIT_FILL`, `BOX_FIT_WIDTH`, `BOX_FIT_HEIGHT`, `BOX_FIT_NONE`, or `BOX_FIT_SCALE_DOWN`.
- `ui.stack(children, align_x:, align_y:, directional:)` layers non-positioned and `ui.positioned(...)` children (supporting RTL start/end when `directional: true`), with topmost children winning hit tests.
- `ui.indexed_stack(children, index:)` keeps all children mounted while laying out only the active index.
- `ui.wrap(children, spacing:, run_spacing:)` flows children into wrapped runs, mirroring horizontally in RTL and reporting vertical overflow.

