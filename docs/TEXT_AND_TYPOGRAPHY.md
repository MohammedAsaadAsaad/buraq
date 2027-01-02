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
still draw without an additional clip. The current row and column layout
does not use these metrics for intrinsic sizing or baseline alignment.

Run `tests/check.sh` to measure a mixed Arabic and English label and inspect
PNG alpha outside two text boxes. The test also verifies that a subsequent
drawing operation can reach outside the clip. It does not verify glyph
selection, cursor positions, selection behavior or editing.
