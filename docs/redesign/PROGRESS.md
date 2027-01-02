# 3.0 development status

- [x] Recovery tag and checkout baseline verified.
- [x] Linux service-only and worker examples pass without display variables.
- [x] Keyed sibling reorder, duplicate rejection, removal and box positioning pass.
- [x] Native PNG alpha and Xvfb window lifecycle examples pass.
- [x] Hybrid counter survives closing and reopening its window.
- [~] Historical audit, runtime, graphics, window and view milestones remain partial.
- [~] Linux primary input and drag dispatch verified. Remaining input and motion work is tracked in [M7](../../TODO.md#m7).

See [test results](TEST_RESULTS.md) and [next session](NEXT_SESSION.md). No release or umbrella cutover.

- [x] Linux eventfd and poll, hybrid deadline coordination, exposure and resize, counter input and independent window close. See [tracker](../../TODO.md).
- [x] Composited X11 alpha and XTest native pointer routing verified through tests/composited.sh.
- [x] Reactive integer labels subscribe per mounted element, coalesce writes and detach on replacement or unmount. Counter and hybrid examples use bindings.

- [x] Generic reference classes and per-specialization closures in Quds ee5b2fd. Buraq 3 buraq_state now exports ValueNotifier<T>. buraq_view binds a typed formatter with bind<T>. Counter and hybrid examples use the new API. See TEST_RESULTS.md for coverage.
- [x] Per-view widget taps and Linux primary input routing. See tests/view and tests/counter_x11.py.
- [x] Primary pointer movement threshold, drag updates and cancellation. See tests/view and tests/counter_x11.py.

- [x] Quds 2ac774c releases temporary if-let values on early exits. See tests/conformance/optional_exit.quds in Quds.
- [x] Widget placement, RGBA backgrounds and draggable transparent X11 example. See tests/view and tests/drag_x11.py.

- [x] Animation deadlines and fullscreen X11 control. See docs/ANIMATIONS.md, examples/transparent_window and tests/drag_x11.py. Explicit reduced motion is tested. Automatic desktop preference detection and VSync remain pending.

- [x] Pango text measurements and bounded Cairo label painting. See tests/graphics and tests/check.sh.

The [master tracker](../../TODO.md) now breaks down M0–M14, official examples and documentation. Use the [continuation prompt](HANDOFF.md) for a fresh agent. This planning checkpoint changes no runtime behavior.

- [x] M6.01 per-view RTL, physical and directional placement, input and cancellation. See tests/view and tests/overlay.

- [x] M6.02 injectable baseline rows, native Pango measurements and cache invalidation. See tests/view, tests/windows and docs/TEXT_AND_TYPOGRAPHY.md. Font, scale and style changes require explicit host invalidation.

- [x] M6.03.01 natural and dry sizing, resize and layout separation, parent size dependency tracking for current box types. See docs/LAYOUT.md and tests/view.

- [x] M6.03.02 per-row layout boundaries, first measured baseline, vertical overflow and per-box counters. See tests/view test_boundaries. Fixed geometry and whole-window painting remain independent.

- [x] M6.03.03.01 sized_box, padding, align and center. See docs/LAYOUT.md and tests/view test_single_child.
- [x] M6.03.03.02 BoxConstraints.enforce, constrained_box and container composition. See docs/LAYOUT.md and tests/view test_constrained_container.
- [x] M6.03.03.03 geo.UNBOUNDED, unconstrained_box, limited_box and overflow_box. See docs/LAYOUT.md and tests/view test_unbounded_wrappers.
- [x] M6.03.04 & M6.03.05 two-pass flex layout (flex_row, flex_column, flexible, expanded, spacer, main/cross alignment, RTL, vertical reverse, overflow). See docs/LAYOUT.md and tests/view test_flex_layout.
- [x] M6.03.06 aspect_ratio, fractionally_sized_box, fitted_box, stack, positioned, indexed_stack and wrap. See docs/LAYOUT.md and tests/view test_multi_and_ratio.
- [x] M6.03.07 intrinsic_width, intrinsic_height, baseline_box, safe_area, layout_builder, orientation_builder (with Orientation enum) + Canvas.set_font in buraq_graphics. See tests/view test_intrinsic_and_builders.
- [x] M6.03.08 offstage, visibility, opacity, clip_rect/rrect/oval (ClipBehavior/ClipShape enums), repaint_boundary, rotated_box and transform_translate/scale (with hit-test inversion). See tests/view test_effects_and_visibility.
- [x] M6.03.09 & M6.03.10 table_grid (LTR/RTL + overflow), SingleLayoutDelegate/MultiLayoutDelegate, custom_single, custom_multi, flow_box and layout counts under changing constraints. M6.03 is complete.
- [x] M6.04 Painting contract in buraq_graphics (Color, Paint, PaintStyle, StrokeCap, StrokeJoin, BlendMode, CustomPainter, transforms, clip_rect, save_layer/restore_layer, draw_rrect, draw_circle, draw_line, linear/radial gradients).
- [x] M6.05 Retention and compositing in buraq_graphics (DrawOpKind, DrawOp, Picture, PictureRecorder, LayerKind, Layer tree, PictureCache with generation eviction). M6 is complete.
- [x] M7.01 Event routing in buraq_view (PointerKind, PointerPhase, PointerButton, CursorKind, PointerPolicy enums, PointerEvent, ignore_pointer, absorb_pointer, mouse_region, pointer_listener, View.dispatch_pointer). M7.02 is next.
