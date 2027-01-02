# Measuring and clipping text on Linux

Call `canvas.measure_text(label)` on an attached Canvas. The result contains
the natural logical width and height rounded to pixels and the first baseline
as a fractional distance from the top. It describes the layout, including
spacing. Ink can extend outside those dimensions.

Measurement and drawing both use PangoCairo with the canvas context, the
system font defaults and UTF-8 byte lengths. The adapter releases the native
layout before returning. Installed fonts, fallback and desktop configuration
affect metrics. Do not assume identical numbers across machines.

Use `canvas.text_in_box(x, y, width, height, label)` to restrict drawing
to a rectangle. It preserves the natural layout and clips overflow. The
X11 widget painter uses this path for labels. Direct calls to `canvas.text`
still draw without an additional clip.

Run `tests/check.sh` to measure a mixed Arabic and English label and inspect
PNG alpha outside two text boxes. The test also verifies that a subsequent
drawing operation can reach outside the clip. It does not verify glyph
selection, cursor positions, selection behavior or editing.

## Baseline rows

Set `align_baseline: true` on a ROW containing direct LABEL children
without individual placements. These labels keep equal-width slots.
Each child starts at the row's largest ascent minus its own baseline.
Its height is clipped to the remaining row height. The row's `ascent`,
`descent` and `overflow` expose the natural line extents and vertical
shortfall. Ordinary rows retain their full-height hit targets.

X11 windows install a native provider. Headless hosts can call
`view.set_measurer(ui.TextMeasurer(callback))` before building. The callback
takes text, slot width and direction, returning a nonnegative finite
`ui.LineMetrics(width, height, baseline)`. Use a pure callback. A view
rejects an unsupported configuration before reconciling the current tree.

The view keeps one measurement per aligned label. Text, width, direction
and the view's metric revision determine reuse. When changing font, scale
or style, the host must call `view.invalidate_text_metrics()`. Replacing
the provider does this automatically. System font changes are not monitored.
The native adapter currently measures natural unwrapped text. Only ascent
and descent changes require layout on a reactive write because the row
assigns width independently of text.
