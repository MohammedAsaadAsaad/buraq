# Local checks

Quds make -j3 test passed 18/18 normal and 18/18 sanitized unit tests, 166 end-to-end checks and zero failures. Optional GDB and wasm-ld tools absent.

DISPLAY=:83 tests/check.sh --windows passed under isolated Xvfb. The script verifies service output, worker sum, headless linkage, PNG alpha samples, window recreation and hybrid completion. Runtime and view fixtures use Quds leak checks plus sanitizers. The additional tick failure and blocked sender cancellation assertions passed in tests/check.sh --headless. Native examples ran in release mode. No native leak, pointer pass-through or compositor verification yet.

Linux wait tests exercise eventfd wake from a joined worker, draining, poll timeout, secondary descriptor readiness, removal and disposal under sanitizers.

Linux Xvfb — tests/check.sh --windows passed with resize and expose coalescing, independent frame counts, two synthetic XSendEvent button presses, WM_DELETE_WINDOW on each window, final count 2 and a hybrid service crossing a zero-window interval. Synthetic events test event dispatch only. Native hit testing requires separate verification.

tests/composited.sh passed on Linux x86-64 with Xvfb 1024x768x24 and xcompmgr -n. The fixture creates overlapping blue and ARGB windows, checks three composited root pixels, then verifies XTest routing to the upper and lower windows before and after emptying the input shape. This covers X11 under a virtual compositor. Physical GPU, window manager stacking policy, Wayland and Android remain unverified.

tests/state runs under sanitizers and Quds leak checking. It exercises growth during callbacks, nested delivery, cancellation before invocation, equal writes, disposal in a callback and rejected operations after disposal.

Reactive labels — tests/composited.sh passed. Sanitized view checks cover coalescing, keyed movement, source replacement, pending updates on disposal and unrelated views. X11 checks assert one extra frame for two writes, unchanged layout count and no redraw in an unrelated window. Both counter and hybrid scenarios pass. To avoid xcompmgr BadWindow diagnostics on short-lived fixtures, lifecycle checks run on bare Xvfb and the pixel and click-through test waits for xcompmgr selection ownership. The rerun had no BadWindow warnings.

## Generic observables

Quds ee5b2fd, Linux x86-64. tests/composited.sh passed on private Xvfb,
including counter input, multiple windows, hybrid and native composition.
tests/view exercises integer and Arabic string bindings in one row, rebinding
a live key across types with a queued stale write, and disposal. Re-ran
`quds run src/main.quds --sanitize --leak-check --no-cache` in tests/state
with boolean and class identity cases alongside the nested dispatch tests.
Both state and view passed sanitizer and leak checks.

Linux tests/composited.sh passed with widget taps. Sanitized view tests cover nested targets, cross-view release, replays, removal and disposal. X11 counter tests send primary pairs, right clicks, an outside release and closure during a press. The final count was two.

Linux tests/composited.sh passed after adding motion. Sanitized tests cover the six-unit boundary, diagonal motion, outside capture, return to origin, handler replacement and finish counts. Synthetic X11 motion suppresses a counter click.

Quds 2ac774c passed make -j3 test with 171 end-to-end checks. The optional_exit fixture previously leaked two allocations (64 bytes). The sanitized run passed after scope tracking. Buraq tests/composited.sh passed on Linux with Xvfb, XTest and xcompmgr including actual transparent_window relocation, root pixel checks and native pointer routing. A separate sanitized tests/view run passed the added placement bounds and negative offset cases.

Sanitized tests/view passed with independent 8 and 16 ms deadlines, missed frames, exact and late endpoints, reverse, reduced motion, invalid interval and disposal.

Linux x86-64, Quds 2ac774c. tests/composited.sh passed on Xvfb 1024x768 with xcompmgr. Checked windowed mode, fullscreen with a 600 ms width animation and fullscreen with immediate reduced-motion width. XTest and root pixel samples verify input and color near the expanding edge, relocation across the screen, pass-through at the old location and tap dismissal. This does not validate hardware acceleration or a desktop window manager.

Linux tests/composited.sh passed with tests/graphics. Verified mixed-script dimensions, baseline range, visible mixed and English text, zero coverage outside the permitted rectangles and drawing after clip restoration. The mask test reads the red channel of extracted grayscale coverage. Including the new alpha channel of the mask originally produced a false positive on blank pixels.

M6.01 Linux Quds 2ac774c. Before implementation the new test failed E209 for set_direction. Sanitized view passed. First composited run encountered Bad Window in xwininfo during close. Retried only that transient query within the existing timeout. tests/composited.sh then passed, including XTest taps before and after mirroring, independent keyed rows and stable listener IDs.

M6.02 Quds 2ac774c Linux. New tests initially failed E200 for missing LineMetrics. Sanitized tests/view passed with fake ascent, descent, overflow, direction, width, epoch, cache reuse and paint-only changes. tests/composited.sh passed including native mixed Arabic and Latin baseline alignment and both fullscreen modes. No compiler changes.

M6.03.01 Linux Quds 2ac774c. Initial tests failed E209 and E208 for missing sizing API and size dependency field. Sanitized tests/view and tests/composited.sh passed with tight and loose dry sizing, cache isolation, committed RTL geometry and Pango natural row sizes. quds emit-c for counter omitted RenderBox.intrinsic.

M6.03.02 Linux Quds 2ac774c. New tests first reported E209 and E208 for missing diagnostics. Sanitized tests/view passed with one row pass for two changed labels, unchanged sibling and root counters, resize fallback, stale queue removal and nested baseline and overflow queries. tests/composited.sh passed.

M6.03.03.01 Linux Quds 2ac774c. Initial E209 for missing sizing factories. Sanitized tests/view passed exact padded center geometry, narrow constraints, invalid configuration rejection, RTL bottom-start, exclusion of padded hit regions and reactive recentering. tests/composited.sh passed.

M6.03.03.02 Linux Quds 2ac774c. Sanitized tests/view passed test_constrained_container covering intersected and incompatible nested constraints, invalid constraint rejection, container margin/background/padding/RTL alignment composition, narrow deflation, tight measurer skip and loose reactive relayout. tests/check.sh --headless and tests/composited.sh passed.

M6.03.03.03 Linux Quds 2ac774c. Sanitized tests/view passed test_unbounded_wrappers covering UnconstrainedBox (both axes and single-axis), LimitedBox (ignored when bounded, active when unbounded), OverflowBox, overflow diagnostics and invalid configuration rejection. tests/check.sh --headless and tests/composited.sh passed.

M6.03.04 & M6.03.05 Linux Quds 2ac774c. Sanitized tests/view passed test_flex_layout covering non-flex + flex two-pass allocation, Expanded, loose Flexible, Spacer, main-axis distribution (space_between, space_evenly), cross-axis alignment (center, stretch), RTL mirroring, vertical reverse column, overflow diagnostics and zero-flex rejection. tests/check.sh --headless and tests/composited.sh passed.

M6.03.06 Linux Quds 2ac774c. Sanitized tests/view passed test_multi_and_ratio covering AspectRatio, FractionallySizedBox, FittedBox (CONTAIN), Stack + Positioned (inset stretch, directional RTL, topmost hit-test), IndexedStack (preserved mount + hidden inactive bounds) and Wrap (multi-run LTR and RTL). tests/check.sh --headless and tests/composited.sh passed.

M6.03.07 Linux Quds 2ac774c. Sanitized tests/view passed test_intrinsic_and_builders covering IntrinsicWidth, IntrinsicHeight, Baseline, SafeArea, LayoutBuilder, OrientationBuilder (Orientation enum) with zero leaks. Canvas.set_font added to buraq_graphics. tests/check.sh --headless and tests/composited.sh passed with unchanged binary sizes.

M6.03.08 Linux Quds 2ac774c. Sanitized tests/view passed test_effects_and_visibility covering Offstage, Visibility (maintain_size), Opacity validation, ClipRect/ClipRRect/ClipOval (ClipBehavior/ClipShape enums), RepaintBoundary, RotatedBox axis swap and Transform hit-test inversion with zero leaks. tests/check.sh --headless and tests/composited.sh passed.

M6.03.09 & M6.03.10 Linux Quds 2ac774c. Sanitized tests/view passed test_table_flow_delegates covering Table (LTR/RTL + overflow), SingleLayoutDelegate/MultiLayoutDelegate, CustomSingleChildLayout, Flow and layout_count under changing constraints with zero leaks. tests/check.sh --headless and tests/composited.sh passed. M6.03 complete.

M6.04 Linux Quds 2ac774c. tests/composited.sh (including tests/graphics) passed with Color, Paint, PaintStyle/StrokeCap/StrokeJoin/BlendMode enums, CustomPainter, draw_rrect, draw_circle, draw_line, draw_linear_gradient, save_layer/restore_layer, and 0-byte binary size delta on all examples.

M6.05 Linux Quds 2ac774c. tests/composited.sh (including tests/graphics) passed with PictureRecorder, Picture display list replay, nested offset/clip/opacity/picture Layer tree, PictureCache hit/eviction/generation increment, and 0-byte binary size delta. M6 complete.

M7.01 Linux Quds 2ac774c. Sanitized tests/view passed test_pointer_routing covering IgnorePointer pass-through, AbsorbPointer blocking, MouseRegion cursor updates and PointerListener scroll/hover/touch/mouse routing with zero leaks and 0-byte binary size delta. tests/check.sh --headless and tests/composited.sh passed.
