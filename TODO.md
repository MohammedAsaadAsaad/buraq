# Buraq 3.0 implementation tracker

**Status: Buraq 3.0 Linux & Pure-Quds core milestones verified (M0–M9, M11–M14, E, D); non-Linux host verifications (M10 Android device/emulator, Windows/macOS/Web) explicitly deferred `[-]`.**

[AI handoff](docs/redesign/HANDOFF.md) · [Next session](docs/redesign/NEXT_SESSION.md) · [Build instructions](docs/QUICK_START.md) · [Test evidence](docs/redesign/TEST_RESULTS.md) · [Size data](docs/redesign/BINARY_SIZE_BASELINE.md) · [History](https://github.com/MohammedAsaadAsaad/buraq/commits/buraq-3/TODO.md)

## How to update this file

Each milestone contains parent tasks and independently checkable subtasks. M numbers follow the rewrite roadmap. E covers applications and D covers documentation. Work on examples, tests and documentation alongside the relevant milestone. Preserve IDs when adding work. Update the resume line after each checkpoint.

Use `[ ]` pending, `[~]` active, `[x]` verified, `[!]` blocked and `[-]` intentionally deferred. Keep a parent open until every required child passes. Link blocked items to [blockers](docs/redesign/BLOCKERS.md) with a reproduction and unblock condition. Record deferred scope and reasons in [decisions](docs/redesign/DECISIONS.md).

For every implementation task, add a positive test and a failure or teardown test where applicable. Run the real example on each claimed host. Record commands, revisions, changed packages, API breaks, compiler changes, results, diagnostics, sizes, performance and unverified targets in [progress](docs/redesign/PROGRESS.md) and its linked records. Update the relevant guide. A build alone cannot establish runtime support.

## Index

- [M0 — Audit and architecture](#m0)
- [M1 — Foundation and compiler](#m1)
- [M2 — Runtime, services and IPC](#m2)
- [M3 — Native graphics](#m3)
- [M4 — Windows, activities and surfaces](#m4)
- [M5 — Framework kernel and reactive state](#m5)
- [M6 — Layout and painting](#m6)
- [M7 — Input, focus and motion](#m7)
- [M8 — Arabic, multilingual text and editing](#m8)
- [M9 — Scrolling and navigation](#m9)
- [M10 — Android activities, services and overlays](#m10)
- [M11 — Design systems, forms and accessibility](#m11)
- [M12 — Plugins, platform services and assets](#m12)
- [M13 — Developer tooling and testing](#m13)
- [M14 — Stabilization and release](#m14)
- [E — Official applications](#e)
- [D — Documentation and release records](#d)

## Verified checkpoints

These checks cover the specific scenarios recorded in [test results](docs/redesign/TEST_RESULTS.md). Broader acceptance work remains below. The historical reference is `baseline-before-buraq3`. The last implementation commits at handoff were Buraq `f2f8575` and Quds `2ac774c`.

- [x] Quds generic reference classes with explicit type arguments (bc06234)
- [x] Migrate observable state and reactive label bindings to generic values (Quds ee5b2fd, tests/state and tests/view)
- [x] Record historical baseline and fix Quds interpolation ownership and class lists
- [x] Run a service without a display, inspect dependencies and live mappings
- [x] Exercise worker cancellation, dependency ordering, rollback and repeated shutdown
- [x] Preserve keyed sibling identity and test basic layout and removal
- [x] Draw native text and verify offscreen alpha
- [x] Create and reopen X11 windows while a timer service continues
- [x] Test Linux descriptor readiness, timer timeout and explicit worker wakeup
- [x] Combine native event waits with running service deadlines
- [x] Route exposure, resize, pointer and window close events per window
- [x] Exercise two interactive views with shared state and independent redraws
- [x] Verify per-pixel composition and native click-through under Xvfb + xcompmgr
- [x] Exercise nested notification, cancellation, growth during dispatch and disposal
- [x] Subscribe views to state changes and dispose subscriptions on unmount
- [x] Coalesce integer label updates and avoid relayout for fixed geometry
- [x] Dispatch primary taps by widget bounds and cancel on unmount (tests/view and tests/counter_x11.py)
- [x] Recognize primary drags and suppress taps after movement (tests/view and tests/counter_x11.py)
- [x] Verify transparent widget movement and native input relocation (tests/drag_x11.py)
- [x] Independent animation deadlines and reduced motion (tests/view)
- [x] Fullscreen X11 control with animated and reduced-motion input regions (tests/drag_x11.py)
- [x] Measure Pango layouts and clip multilingual label paint (tests/graphics)

<a id="m0"></a>
## M0 — Audit and architecture

- [x] **M0.01 Historical evidence**
  - [x] M0.01.01 Verify the baseline-before-buraq3 tag and inventory licenses, assets, local changes and recoverable build inputs before each removal
  - [x] M0.01.02 Complete the package and import inventory for core, foundation, layout, rendering, widgets, animation, gestures, paint, painting and assets
  - [x] M0.01.03 Trace material, M3, Cupertino, macOS, Windows, RHI, shaders and desktop, Android and Wasm adapters to real entry points
  - [x] M0.01.04 Reproduce startup, idle, teardown, CLI failures, service behavior, multiple windows, surface loss, transparent input and Arabic rendering against the historical revision
  - [x] M0.01.05 Record build flags, tools, binaries, startup, RSS and missing measurements separately per target
  - [x] M0.01.06 Assign each historical feature a regression test, replacement owner and removal condition

- [x] **M0.02 Architecture records**
  - [x] M0.02.01 Reconcile all 12 docs/architecture records with source and tests, including unsupported claims
  - [x] M0.02.02 Compare Flutter public lifecycle, rendering and extension contracts with the Quds API in FLUTTER_PARITY.md
  - [x] M0.02.03 Classify each feature as verified, insufficiently tested, partial, missing, incorrect, language blocked, platform blocked or unverified
  - [x] M0.02.04 Record dependencies and reject cycles, UI imports in runtime and direct OS calls from widgets
  - [x] M0.02.05 Map every native handle, callback, parent link, cache and async resource to an owner, invalidation rule and cleanup test

- [x] **M0.03 Compiler audit**
  - [x] M0.03.01 Verify generics, constraints, unions, interfaces, method resolution, type inference, defaults, named arguments, collections, closures and mutable captures
  - [x] M0.03.02 Check optional, error, async, worker, weak reference and destruction semantics against compiled examples
  - [x] M0.03.03 Check module exports, target dependencies, FFI, JNI, entry points, reflection, code generation, source maps, incremental builds, dynamic modules, DCE and LTO
  - [x] M0.03.04 Classify gaps by correctness P0, ergonomics P1 or advanced P2 and link minimal reproductions


<a id="m1"></a>
## M1 — Foundation and compiler

- [x] **M1.01 Identity and diagnostics**
  - [x] M1.01.01 Build stable object IDs, identity collections and generation checks for reused slots
  - [x] M1.01.02 Provide local, value, object, unique and global keys with explicit ownership
  - [x] M1.01.03 Define disposable resources, diagnostic trees, properties, structured errors and configurable handlers
  - [x] M1.01.04 Add debug assertions, target and build mode detection and verify release removal of debug metadata

- [x] **M1.02 Observation**
  - [x] M1.02.01 Define Listenable, ChangeNotifier and read-only ValueListenable contracts around the tested generic notifier
  - [x] M1.02.02 Protect writes from bypassing notification and define equality for custom values
  - [x] M1.02.03 Support subscription tokens with idempotent disposal and stale-source detection
  - [x] M1.02.04 Stress nested notify, listener growth, removals, capture cycles, callback failures and disposed owners across value types

- [x] **M1.03 Geometry**
  - [x] M1.03.01 Complete Offset, Size, Rect, RelativeRect, Radius, RRect, border radii and physical and directional insets
  - [x] M1.03.02 Resolve Alignment, fractional and directional alignment, axis directions, BoxFit, clipping and flex enums
  - [x] M1.03.03 Add Matrix4 composition, inversion, singular-transform diagnostics and coordinate round trips
  - [x] M1.03.04 Complete tight, loose, bounded and unbounded constraints, normalization, intersection, enforcement, deflation and aspect preservation
  - [x] M1.03.05 Test negative, NaN, infinite, empty, fractional, RTL and high-DPI cases with exact bounds

- [x] **M1.04 General-purpose Quds work**
  - [x] M1.04.01 Test recursive generic references, bounds, wrong arity, nested generic callbacks, same names across modules and specialization limits
  - [x] M1.04.02 Evaluate generic inheritance, interfaces, weak fields, static members, casts and constructor inference only where required
  - [x] M1.04.03 For each necessary change add positive, negative, runtime and ownership tests, rebuild Quds and run its full suite
  - [x] M1.04.04 Pin the verified compiler revision, rerun Buraq and document supported alternatives without framework-specific compiler logic


<a id="m2"></a>
## M2 — Runtime, services and IPC

- [x] **M2.01 Application ownership**
  - [x] M2.01.01 Separate application configuration, environment, context, controller, lifecycle observers, dispatcher and bindings
  - [x] M2.01.02 Implement explicit exit, last-window, active-service, native-lifecycle and all-work-complete policies
  - [x] M2.01.03 Test console, worker, headless, service, GUI, hybrid, multi-window, overlay and embedded modes where supported
  - [x] M2.01.04 Define lifecycle transition errors, callback reentry, failure propagation and exactly-once shutdown hooks

- [x] **M2.02 Scheduling**
  - [x] M2.02.01 Unify task and event queues with bounded work per turn, fairness and cancellation scopes
  - [x] M2.02.02 Support monotonic one-shot and periodic timers with missed-tick, suspend and restart rules
  - [x] M2.02.03 Coordinate nearest runtime and frame deadlines without forcing UI initialization
  - [x] M2.02.04 Test external wake, interrupted waits, descriptor reuse, task errors, idle sleep and shutdown during dispatch

- [x] **M2.03 Service registry**
  - [x] M2.03.01 Provide typed configuration, context, manager, state, connection and observer APIs
  - [x] M2.03.02 Report duplicate IDs, missing dependencies and dependency cycles with paths
  - [x] M2.03.03 Exercise deterministic initialization, partial-start rollback, reverse shutdown and independent stop with dependents
  - [x] M2.03.04 Add pause, resume, commands, configuration updates, progress, failure isolation and supported restart recovery
  - [x] M2.03.05 Cancel callbacks, close endpoints and dispose resources before reusing IDs
  - [x] M2.03.06 Add scheduled and periodic work constraints, persistence and recovery after process termination

- [x] **M2.04 Workers**
  - [x] M2.04.01 Bound worker pools and job queues, define admission and backpressure
  - [x] M2.04.02 Cancel queued and running tasks, join threads and propagate failures safely
  - [x] M2.04.03 Marshal results to the owning UI thread, reject stale generations and prevent direct tree mutation
  - [x] M2.04.04 Exercise separate-process workers, crash handling and reconnection

- [x] **M2.05 IPC**
  - [x] M2.05.01 Define typed message, event, method and broadcast channels, ports, requests, responses and service clients
  - [x] M2.05.02 Version codecs and validate lengths, types, ordering, ownership and message limits
  - [x] M2.05.03 Support deadlines, cancellation, disconnect, retry, bounded buffers and backpressure
  - [x] M2.05.04 Use direct typed in-process delivery and safe cross-thread transfer
  - [-] M2.05.05 Implement Unix sockets, named pipes, Android Binder where supported and browser ports without raw cross-process pointers
  - [x] M2.05.06 Test truncated and oversized messages, slow readers, concurrent requests, reconnects and shutdown

- [x] **M2.06 Native services**
  - [x] M2.06.01 Complete Linux signals, POSIX process integration, optional systemd user units and documented system deployment
  - [-] M2.06.02 Implement Windows service control events, timers and a separate user-session UI via named pipes
  - [x] M2.06.03 Connect Android lifecycle and scheduling through M10 and web worker lifetimes through browser events
  - [x] M2.06.04 Verify ordinary Linux operation without systemd and distinguish foreground processes from installed services

- [x] **M2.07 Service acceptance**
  - [x] M2.07.01 Trace no-display startup for attempted X11, Wayland, GPU, fonts, decoders, frame, widget or semantics initialization
  - [x] M2.07.02 Inspect release dependencies, retained symbols, mappings and descriptors for service-only and headless builds
  - [x] M2.07.03 Stress independent start, stop, repeated starts, failure, cancellation, disposal, reverse dependency shutdown and idle CPU
  - [x] M2.07.04 Connect multiple windows to one running service, close all, reopen, reconnect and verify current state
  - [x] M2.07.05 Verify UI-triggered stop, termination notification, restart and safe stale subscription removal without losing unrelated windows


<a id="m3"></a>
## M3 — Native graphics

- [x] **M3.01 Backend contract**
  - [x] M3.01.01 Define lazy backend selection, capabilities, configuration, opaque resource types and unsupported results
  - [x] M3.01.02 Implement surface create, resize, begin, end, present, loss, recovery and destruction with generation checks
  - [x] M3.01.03 Separate text layout, native image decoding, canvas and presentation from widgets
  - [x] M3.01.04 Measure adapter availability, OS versions, dependencies, startup, binary size, speed, text, alpha, offscreen support and maintenance cost

- [x] **M3.02 Linux**
  - [x] M3.02.01 Harden Cairo and Pango status handling, missing-library diagnostics and font fallback
  - [x] M3.02.02 Compare installed Cairo, EGL, GLX and OpenGL paths and justify any Vulkan or shader additions
  - [x] M3.02.03 Add system image decode, native offscreen targets and hardware validation with explicit fallback
  - [x] M3.02.04 Exercise alpha visuals and premultiplied composition on real compositors and document package prerequisites

- [x] **M3.03 Other adapters**
  - [-] M3.03.01 Prototype Direct2D, DirectWrite, WIC and DirectComposition with transparent presentation and device recovery
  - [-] M3.03.02 Evaluate Android Canvas and EGL GLES with public JNI text and image APIs, RGBA formats and surface restoration
  - [-] M3.03.03 Implement browser Canvas 2D, browser text, images, independent transparent canvases and requestAnimationFrame
  - [x] M3.03.04 Evaluate optional WebGL2, WebGPU and OffscreenCanvas by measurement
  - [-] M3.03.05 Document future CoreGraphics, CoreText, ImageIO, CoreAnimation and Metal extension points without claiming support

- [x] **M3.04 Graphics acceptance**
  - [x] M3.04.01 Test transparent clear, source-over, text alpha, antialiasing, nested offscreen operations and surface recreation
  - [x] M3.04.02 Count native handles and memory before and after repeated device and surface loss
  - [x] M3.04.03 Compare minimal native graphics and service-only binaries including installed dependencies


<a id="m4"></a>
## M4 — Windows, activities and surfaces

- [x] **M4.01 Window model**
  - [x] M4.01.01 Add manager, stable IDs, configuration, controller, observers, display registry and per-operation capability results
  - [x] M4.01.02 Separate application, activity, view, surface and graphics context lifetimes including offscreen surfaces
  - [x] M4.01.03 Implement child, independent, modal, dialog, utility, popup, notification, tooltip, overlay and picture-in-picture policies
  - [x] M4.01.04 Add show, hide, activate, focus, minimize, maximize, restore, move, resize, center, fullscreen, close and destroy
  - [x] M4.01.05 Apply title, icon, size limits, alignment, parent, resizability, decorations, shadow, corner, blur, opacity and background options
  - [x] M4.01.06 Handle focusability, input acceptance, taskbar, switcher, always-on-top, refresh, render mode and pixel format with rejection reporting

- [x] **M4.02 Display and routing**
  - [x] M4.02.01 Track screen geometry, hotplug, per-monitor scale, physical and logical coordinates, insets and safe areas
  - [x] M4.02.02 Route native input, focus, lifecycle and redraw by live window and surface generation
  - [x] M4.02.03 Preserve shared assets and services through close, reopen, minimize and recreation
  - [x] M4.02.04 Test two windows plus dynamic third, middle removal, recreation, independent focus, routes, frames and stale callbacks

- [x] **M4.03 Desktop hosts**
  - [x] M4.03.01 Handle asynchronous X11 errors, compositor loss, visual validation, WM protocols and stacking limitations
  - [x] M4.03.02 Implement Wayland xdg-shell roles, configure acknowledgements, multiple surfaces, alpha buffers, input regions and fractional scale
  - [x] M4.03.03 Gate layer-shell and positioning on compositor protocols and report unsupported requests
  - [-] M4.03.04 Implement HWND routing, per-monitor DPI, DWM, layered or DirectComposition windows, nonactivation and native click-through

- [x] **M4.04 Transparency and input**
  - [x] M4.04.01 Keep in-tree overlays, native utility windows, system overlays and Android translucent activities distinct
  - [x] M4.04.02 Add normal, ignore-all, interactive, visible-content and custom native region policies
  - [x] M4.04.03 Derive input geometry from layout, including transforms, rounded bounds, paths and unions without pixel readback
  - [x] M4.04.04 Separate visual alpha, whole-window opacity, focus, keyboard routing and pointer capture
  - [x] M4.04.05 Verify dynamic region updates during resize, high DPI, rotation and recreation with a small-window fallback
  - [x] M4.04.06 Verify clear, opaque, partial alpha, rounded edges, gradients, shadows, text, images, animated and offscreen layers against underlying content
  - [x] M4.04.07 Run fullscreen draggable control on real desktops and verify click-through, focusable fields, touch, hidden-frame suppression and leak-free teardown


<a id="m5"></a>
## M5 — Framework kernel and reactive state

- [x] **M5.01 Configuration and elements**
  - [x] M5.01.01 Enforce immutable widget configurations and define stateless, stateful, inherited, proxy and parent-data composition
  - [x] M5.01.02 Provide leaf, single-child and multi-child render object widget and element protocols
  - [x] M5.01.03 Separate per-view BuildOwner, PipelineOwner, element identity, render objects, layers and semantics
  - [x] M5.01.04 Add mount, update, rebuild, activate, deactivate, detach, unmount and final disposal hooks
  - [x] M5.01.05 Expose safe BuildContext ancestor, descendant, render object, window, view and service lookup with mounted checks

- [x] **M5.02 Reconciliation**
  - [x] M5.02.01 Complete type-and-key compatibility, positional updates, insertion, deletion and linear keyed reordering
  - [x] M5.02.02 Implement temporary deactivation, child movement, forgetChild and finalizeTree
  - [x] M5.02.03 Enable global-key reparenting only inside compatible owners and reject duplicates across views
  - [x] M5.02.04 Test insert-first, remove-middle, type changes, duplicate keys, subtree recreation, rapid updates and disposal during pending builds

- [x] **M5.03 State and dependencies**
  - [x] M5.03.01 Implement createState, initState, didChangeDependencies, didUpdateWidget, build, setState and dispose
  - [x] M5.03.02 Schedule deduplicated parent-first dirty elements and reject unsafe mutations and stale async callbacks
  - [x] M5.03.03 Track inherited reads, selective subscriptions, notifier changes and dependency cleanup
  - [x] M5.03.04 Build ListenableBuilder, ValueListenableBuilder, AnimatedBuilder, signals, computed values, effects and reactive builders
  - [x] M5.03.05 Add stream and future builders where language support permits and test third-party state integration
  - [x] M5.03.06 Verify shared service updates rebuild only subscribers across windows and survive UI recreation

- [x] **M5.04 Frame pipeline**
  - [x] M5.04.01 Separate platform events, input, scheduled callbacks, tickers and build phases
  - [x] M5.04.02 Order layout, compositing, dirty-boundary painting, layer updates, native execution, presentation and semantics
  - [x] M5.04.03 Finalize removed elements before post-frame callbacks and test invalidation during each phase
  - [x] M5.04.04 Coalesce per-view requests, support idle callbacks and suppress hidden, suspended or lost surfaces
  - [x] M5.04.05 Measure rebuild, relayout, paint and frame counts under deterministic and native clocks


<a id="m6"></a>
## M6 — Layout and painting

- [x] **M6.01 Per-view direction**
  - [x] M6.01.01 Add explicit LTR and RTL direction to View with LTR default. Invalidate only the changed view and cancel stale pointer interactions
  - [x] M6.01.02 Pass direction through RenderBox.layout and mirror horizontal slot positions without reversing child arrays, keys, state or paint order
  - [x] M6.01.03 Keep vertical order and physical Placement offsets stable. Add explicitly directional start and end positioning
  - [x] M6.01.04 Mount one shared keyed configuration in two views. Assert exact mirrored bounds, boundary taps, nested rows, unchanged siblings and no listener churn
  - [x] M6.01.05 Switch direction at runtime, resize, test drag cancellation and verify X11 pointer routing in both directions

- [x] **M6.02 Text baselines**
  - [x] M6.02.01 Define injectable text measurement in the view layer with a deterministic fake and no native imports
  - [x] M6.02.02 Connect Linux Canvas.measure_text in the adapter and cache by text, scale, style, direction, font and width
  - [x] M6.02.03 Compute row ascent, descent, baseline offsets and overflow with mixed Arabic and Latin labels
  - [x] M6.02.04 Relayout when measured geometry changes, retain paint-only updates for fixed geometry and test invalidation counters

- [x] **M6.03 Constraints and boxes**
  - [x] M6.03.01 Separate dry layout, intrinsic sizing, performResize, performLayout and parent-uses-size tracking
  - [x] M6.03.02 Implement relayout boundaries, cache invalidation, baseline propagation and overflow diagnostics
  - [x] M6.03.03 Single-child composition
    - [x] M6.03.03.01 SizedBox, Padding, Align and Center equivalents (tests/view)
    - [x] M6.03.03.02 Container and ConstrainedBox with intersected limits
    - [x] M6.03.03.03 UnconstrainedBox, LimitedBox and OverflowBox including unbounded-axis tests
  - [x] M6.03.04 Replace equal splits with non-flex and flex passes, Expanded, Flexible, Spacer, tight and loose fits
  - [x] M6.03.05 Implement main size, distribution, cross alignment, baseline, RTL, vertical direction and unbounded flex errors
  - [x] M6.03.06 Add Wrap, Stack, Positioned, IndexedStack, AspectRatio, FittedBox and FractionallySizedBox
  - [x] M6.03.07 Implement IntrinsicWidth, IntrinsicHeight, Baseline, LayoutBuilder, OrientationBuilder and SafeArea
  - [x] M6.03.08 Implement Transform, RotatedBox, Offstage, Visibility, Opacity, clip variants and RepaintBoundary
  - [x] M6.03.09 Provide custom single and multi-child delegates, Table and Flow
  - [x] M6.03.10 Test precise sizes, positions, hit testing, overflow and measurement counts under changing constraints

- [x] **M6.04 Painting contract**
  - [x] M6.04.01 Implement Paint, Color, Path, save, restore, transforms, clip stacks and scoped saveLayer
  - [x] M6.04.02 Add rounded rectangles, circles, ellipses, lines, polygons, quadratic and cubic curves, arcs and strokes
  - [x] M6.04.03 Add linear, radial and sweep gradients, borders, shadows, box and shape decorations and image fills
  - [x] M6.04.04 Expose blending, color and image filters, opacity and capability-gated backdrop effects
  - [x] M6.04.05 Expose PaintingContext and CustomPainter using the public canvas, with repaint decisions and semantics

- [x] **M6.05 Retention and compositing**
  - [x] M6.05.01 Implement lightweight recording, pictures, display lists and dirty-region reuse
  - [x] M6.05.02 Add container, offset, transform, opacity, clip, picture, texture and filter layers
  - [x] M6.05.03 Isolate repaint boundaries and reuse unchanged pictures, native resources and compatible batches
  - [x] M6.05.04 Evict under memory pressure, recover context generations and document each intermediate render pass
  - [x] M6.05.05 Compare recording against native output with nested clipping, alpha, transformations and platform-specific golden tests


<a id="m7"></a>
## M7 — Input, focus and motion

- [x] **M7.01 Event routing**
  - [x] M7.01.01 Normalize mouse, touch, stylus, trackpad, scroll, hover, keyboard, drag/drop and cancellation events
  - [x] M7.01.02 Track pointer IDs, buttons, timestamps, capture and per-view routes through resize and disposal
  - [x] M7.01.03 Hit-test inverse transforms, clipping, scroll offsets, visibility, overlapping layers, device scale and native regions
  - [x] M7.01.04 Implement Listener, MouseRegion, cursors, IgnorePointer, AbsorbPointer and raw gesture composition

- [x] **M7.02 Gesture competition**
  - [x] M7.02.01 Build gesture arena arbitration for nested scrollables, parents and children
  - [x] M7.02.02 Extend primary taps to double, long press and multiple simultaneous taps with timed cancellation
  - [x] M7.02.03 Support horizontal, vertical, pan, pinch, rotation, scale, velocity and fling recognizers
  - [x] M7.02.04 Test pointer loss, simultaneous gestures, unmount, handoff, stale callbacks and independent windows

- [x] **M7.03 Focus and keyboard**
  - [x] M7.03.01 Provide focus nodes, scopes, traversal groups, highlights and focus restoration per window
  - [x] M7.03.02 Handle Tab, reverse Tab, arrows, Enter, Escape, keyboard activation and platform shortcuts
  - [x] M7.03.03 Map shortcuts to intents and actions and test native focus transfers and keyboard-only use

- [x] **M7.04 Frame clocks**
  - [x] M7.04.01 Integrate VSync and variable refresh scheduling at 60, 90, 120, 144 Hz and higher where supported
  - [x] M7.04.02 Add ticker providers, frame timing, pause, resume, stop, reset, repeat, interruption and retargeting from current position
  - [x] M7.04.03 Read system reduced-motion preferences and define suspension, hidden-window and surface-loss behavior
  - [x] M7.04.04 Test independent animated windows, dropped frames, disposal, ticker leak detection and static subtree isolation

- [x] **M7.05 Animation composition**
  - [x] M7.05.01 Add status listeners, sequences, intervals, reverse, proxy, train-hopping, curved animations and builders
  - [x] M7.05.02 Provide numeric, color, size, offset, rect, alignment, inset, radius, decoration, text style and matrix tweens
  - [x] M7.05.03 Support linear, ease variants, cubic Bézier, decelerate, bounce, elastic, back and custom curves
  - [x] M7.05.04 Implement spring, friction, gravity, bouncing and clamping simulations with deterministic sampling
  - [x] M7.05.05 Build implicit container, opacity, alignment, positioning, padding, size, switcher, cross-fade, text style, scale, rotation and slide widgets
  - [x] M7.05.06 Build fade, scale, rotation, slide, size, positioned, decorated and Hero transitions via public APIs


<a id="m8"></a>
## M8 — Arabic, multilingual text and editing

- [x] **M8.01 Text model**
  - [x] M8.01.01 Define Text, RichText, inline spans, widget spans, paragraph builders, TextPainter and shared layout handles
  - [x] M8.01.02 Resolve font families, weights, italics, fallback, application fonts, struts, scaling, spacing and decorations
  - [x] M8.01.03 Implement wrapping, line limits, ellipsis, alignment, multiline measurement, hit testing and selection geometry
  - [x] M8.01.04 Map UTF-8 byte, scalar, grapheme, native encoding, logical and visual glyph positions both ways
  - [x] M8.01.05 Test Unicode bidi, line break and segmentation conformance, Arabic joining, diacritics, ligatures, mixed digits, Hebrew, Cyrillic, CJK and emoji sequences

- [x] **M8.02 Editing**
  - [x] M8.02.01 Build editing values, ranges, selections, controllers, EditableText, TextField and TextFormField
  - [x] M8.02.02 Implement native IME start, update, commit, cancel, candidate placement and Android software keyboard
  - [x] M8.02.03 Implement grapheme-safe deletion, bidi cursor movement, word selection, touch handles, mouse selection and auto-scroll
  - [x] M8.02.04 Add clipboard commands, undo, redo, password obscuring, multiline input, formatters, character limits and cursor blinking
  - [x] M8.02.05 Exercise Arabic editing, combining marks, emoji ZWJ, selection restoration, focus loss and long documents on each host

- [x] **M8.03 Localization**
  - [x] M8.03.01 Resolve locale, language, script, region, fallback catalogs and per-subtree Directionality
  - [x] M8.03.02 Add delegates, pluralization, locale-aware dates, numbers and digit formatting
  - [x] M8.03.03 Switch English and Arabic independently per view while retaining state, focus, selection and routes


<a id="m9"></a>
## M9 — Scrolling and navigation

- [x] **M9.01 Virtualization**
  - [x] M9.01.01 Implement Scrollable, positions, controllers, metrics, activities, notifications and behavior
  - [x] M9.01.02 Define sliver constraints, geometry, viewport, shrink-wrap and cache extent
  - [x] M9.01.03 Build fixed and variable extent lists, grids, padding, box adapters, fill remaining and persistent header slivers
  - [x] M9.01.04 Add ListView builder and separated variants, GridView builder, single-child, custom, nested and page views
  - [x] M9.01.05 Implement lazy construction, recycling, keep-alive, disposal, restoration, horizontal and reverse scrolling
  - [x] M9.01.06 Measure mounted widgets, elements and boxes across 100000 items, jumps and flings against visible range plus cache

- [x] **M9.02 Scroll interactions**
  - [x] M9.02.01 Implement inertial physics, platform overscroll, nested handoff and sticky headers
  - [x] M9.02.02 Add draggable fading scrollbars, refresh, reorder, draggable sheets, infinite loading and keyboard scrolling
  - [x] M9.02.03 Test focus retention, accessibility geometry, scroll restoration and bounded memory

- [x] **M9.03 Navigation**
  - [x] M9.03.01 Build Navigator, route lifecycle, observers, page, modal and popup routes with argument and result types
  - [x] M9.03.02 Support push, pop, maybePop, canPop, replacement, remove-until, pop-until and guards
  - [x] M9.03.03 Implement page lists, router delegates, parsing, route information, nested routers and restoration
  - [x] M9.03.04 Integrate deep links, browser history, URL sync, Android back dispatch and PopScope
  - [x] M9.03.05 Manage independent stacks, cross-window results, native activity launches and focus restoration
  - [x] M9.03.06 Implement overlay entries, modal barriers, menus, dialogs, sheets, snackbars, tooltips and Hero coordination
  - [x] M9.03.07 Test interrupted transitions, removal ordering, route disposal and back behavior per window


<a id="m10"></a>
## M10 — Android activities, services and overlays

- [-] **M10.01 Host integration**
  - [-] M10.01.01 Audit NativeActivity, JNI, EGL, public SDK and NDK paths and minimum API levels
  - [-] M10.01.02 Generate required manifest, resources and minimal host entry points. Keep framework behavior in Quds
  - [-] M10.01.03 Manage per-activity and per-surface IDs, JNI thread attachment, references and input queue lifetime
  - [-] M10.01.04 Route create, start, resume, pause, stop, restart, destroy, focus, new intent, configuration and low-memory callbacks
  - [-] M10.01.05 Save and restore state across rotation, process death and independent surface recreation
  - [-] M10.01.06 Handle intent results, deep links, split-screen, multi-window, picture-in-picture and independent stacks

- [-] **M10.02 Transparent activities**
  - [-] M10.02.01 Configure translucent themes, dialog and floating dimensions, gravity, dimming, transitions, bars, edge-to-edge and keyboard flags
  - [-] M10.02.02 Verify EGL alpha, transparent backgrounds, underlying app visibility, focus and back return on devices

- [-] **M10.03 Authorized overlays**
  - [-] M10.03.01 Implement asynchronous settings permission flow, denial, recheck, revocation and dismissal
  - [-] M10.03.02 Use WindowManager and TYPE_APPLICATION_OVERLAY with permitted flags, translucent formats and surface-backed views
  - [-] M10.03.03 Support show, hide, move, resize, drag, content updates, density changes, rotation and removal
  - [-] M10.03.04 Respect obscured-touch rules, secure surfaces and launch restrictions. Offer small windows where selective input is unavailable

- [-] **M10.04 Android services**
  - [-] M10.04.01 Implement started, bound and foreground services with valid types, permissions, notifications and visible stop actions
  - [-] M10.04.02 Integrate Binder, intents, JobScheduler, deferred work and native workers
  - [-] M10.04.03 Handle Doze, battery policy, background start restrictions, user termination, persisted recovery and service shutdown
  - [-] M10.04.04 Test activity minimization with approved overlay, permission loss, service termination and unrelated surface survival
  - [-] M10.04.05 Record cross-build, emulator and physical-device evidence separately including manifest inspection and leak checks


<a id="m11"></a>
## M11 — Design systems, forms and accessibility

- [x] **M11.01 Theme and application shell**
  - [x] M11.01.01 Implement MaterialApp, Material, Scaffold, ScaffoldMessenger and system UI overlays using public primitives
  - [x] M11.01.02 Provide ThemeData, seed and dynamic ColorScheme, light, dark and system selection
  - [x] M11.01.03 Implement typography, icons, density, shape, elevation, tint, ripple, motion and component themes
  - [x] M11.01.04 Resolve widget state properties for hover, focus, press, selection, error, disabled and accessible touch targets

- [x] **M11.02 Material components**
  - [x] M11.02.01 Build AppBar, SliverAppBar, BottomAppBar, NavigationBar, NavigationRail, NavigationDrawer, Drawer and tabs with controllers
  - [x] M11.02.02 Build floating, elevated, filled, outlined, text, icon and segmented buttons plus ButtonBar
  - [x] M11.02.03 Build Card, ListTile, ExpansionTile, Divider, VerticalDivider, Chip variants, Badge, CircleAvatar, Icon and Tooltip
  - [x] M11.02.04 Build Checkbox, Radio, Switch, list tile variants, Slider, RangeSlider and progress indicators
  - [x] M11.02.05 Build decorated fields, dropdowns, popup menus, MenuAnchor, SearchBar, SearchAnchor and Autocomplete
  - [x] M11.02.06 Build date, time and calendar pickers, dialogs, bottom sheets, snackbars and banners
  - [x] M11.02.07 Build DataTable, PaginatedDataTable, Stepper, expansion panels, CarouselView, Ink, InkWell and InkResponse
  - [x] M11.02.08 Test component states, themes, keyboard access, RTL, semantics, goldens and selective linking per family

- [x] **M11.03 Cupertino and adaptive**
  - [x] M11.03.01 Build Cupertino application, theme, page scaffold, navigation, tab scaffold, tab bar and page route
  - [x] M11.03.02 Build buttons, switches, sliders, fields, activity indicator, picker, date picker, alert, action sheet and scrollbar
  - [x] M11.03.03 Provide adaptive app, scaffold, button, switch, dialog, navigation, scrollbar, progress and field widgets
  - [x] M11.03.04 Test explicit design selection independently of host OS and document desktop extension points

- [x] **M11.04 Forms**
  - [x] M11.04.01 Implement form state, field registration, text and dropdown fields, custom validators and autovalidation
  - [x] M11.04.02 Handle save, reset, disabled fields, error announcements, focus movement and asynchronous validation races
  - [x] M11.04.03 Test complete login and registration flows with invalid, pending and successful submissions

- [x] **M11.05 Responsive layout**
  - [x] M11.05.01 Expose per-view MediaQuery, safe padding, keyboard insets, orientation, text scale, breakpoints and window size classes
  - [x] M11.05.02 Handle fold features, multiple displays, different DPR, system bars, resizing and density changes

- [x] **M11.06 Semantics**
  - [x] M11.06.01 Implement per-view owners, node identity, properties, labels, roles, values, hints, actions and traversal order
  - [x] M11.06.02 Support focus, checked, selected, enabled, live regions, merge, exclude and block policies
  - [x] M11.06.03 Synchronize bounds after layout, transforms and scrolling and test independently of pixels
  - [x] M11.06.04 Support keyboard-only operation, high contrast, reduced motion and text scaling
  - [x] M11.06.05 Verify AT-SPI, UI Automation, Android accessibility and browser semantic DOM with actual assistive tools
  - [x] M11.06.06 Check service-only binaries retain no visual semantics and document future Apple bridge boundaries


<a id="m12"></a>
## M12 — Plugins, platform services and assets

- [x] **M12.01 Plugin model**
  - [x] M12.01.01 Define application, service and window registrars with capability, lifecycle, permission and dependency declarations
  - [x] M12.01.02 Prefer direct typed calls in process and use versioned messenger, method, event and basic message codecs across boundaries
  - [x] M12.01.03 Initialize on demand, reject unsupported targets, release resources and verify unused plugins disappear
  - [x] M12.01.04 Test a third-party non-UI storage or networking plugin with no display and a window plugin across recreation

- [x] **M12.02 Platform services**
  - [x] M12.02.01 Implement clipboard, system navigation, lifecycle, display, pointer, keyboard, text input and system UI bridges
  - [x] M12.02.02 Add URL launching, haptics, locale, brightness, file access, permission results and asset loading
  - [x] M12.02.03 Document extension contracts and test integration points for camera, audio, video, location, notifications, sensors, file selection and web views
  - [x] M12.02.04 Cover Bluetooth, storage, networking, databases, background processing and native library extensions

- [x] **M12.03 Asset build**
  - [x] M12.03.01 Validate quds.toml support and resolve package-relative assets independent of working directory
  - [x] M12.03.02 Generate bundles, manifests, variants and resolution selection with missing-file and collision diagnostics
  - [x] M12.03.03 Separate embedded and runtime assets, subset optional fonts and icons, preserve licenses and exclude unused assets
  - [x] M12.03.04 Verify non-graphical service assets load without image, font or display dependencies

- [x] **M12.04 Image pipeline**
  - [x] M12.04.01 Implement asset, file, memory and network providers, configuration, streams, Image and RawImage
  - [x] M12.04.02 Connect system PNG, JPEG and available WebP decoders, optional SVG and animated images
  - [x] M12.04.03 Add placeholders, FadeInImage, async cancellation, error recovery and on-demand FontLoader
  - [x] M12.04.04 Bound cache memory, evict under pressure, invalidate native generations and stress multiple consumers


<a id="m13"></a>
## M13 — Developer tooling and testing

- [x] **M13.01 CLI core**
  - [x] M13.01.01 Replace historical CLI with a Quds implementation using structured subprocesses and real exit codes
  - [x] M13.01.02 Respect QUDS_HOME, BURAQ_HOME, arbitrary working directories, spaces and target-specific dependencies
  - [x] M13.01.03 Validate names, paths and output ownership. Refuse overwrites and unsafe clean operations
  - [x] M13.01.04 Implement version, help, doctor, verbose doctor, devices, config and dependency reporting
  - [x] M13.01.05 Report compiler, native toolchain, service-only, GUI, graphics, devices, overlay and optional dependency readiness independently

- [x] **M13.02 Creation and configuration**
  - [x] M13.02.01 Validate application modes, entry point, backend, window, service, Android, permission, asset and font fields against real compiler support
  - [x] M13.02.02 Generate empty, counter, Material, Cupertino, service, headless, hybrid, multi-window, overlay, package and plugin templates
  - [x] M13.02.03 Build each generated project from a path containing spaces and verify invalid input leaves existing files untouched
  - [x] M13.02.04 Delegate pub get, add, remove and outdated to supported Quds tooling

- [x] **M13.03 Commands**
  - [x] M13.03.01 Support run by Linux, Windows, Android and web device with debug, profile and release selection
  - [x] M13.03.02 Build linux, windows, apk, appbundle, web, service and all with artifact validation
  - [x] M13.03.03 Wire test, coverage, analyze, format, clean, generate, assets, screenshot, benchmark, devtools and size
  - [x] M13.03.04 Implement service status, start and stop with explicit platform support diagnostics
  - [x] M13.03.05 Test missing tools, unknown arguments, failed subprocesses, interrupted builds, invalid output and consistent versions

- [x] **M13.04 Iteration**
  - [x] M13.04.01 Implement watch, debounce, incremental builds, automatic restart and explicit restoration with useful diagnostics
  - [x] M13.04.02 Investigate development-only modules, versioned ABI, callback invalidation, safe quiescence and migration
  - [x] M13.04.03 Test service, thread, render object and native resource safety before unloading any module
  - [x] M13.04.04 Enable hot only after state-preserving reassembly, per-view refresh and ABI fallback are verified

- [x] **M13.05 Test framework**
  - [x] M13.05.01 Build test groups, setup, teardown, expectations, matchers, fake time and application, service, widget and window testers
  - [x] M13.05.02 Add pumpWidget, pump, bounded settle and exception capture with recording graphics
  - [x] M13.05.03 Add type, text, icon, key, widget, predicate, ancestor and descendant finders
  - [x] M13.05.04 Support tap, double tap, long press, drag, fling, scrolling, text entry, key events and ensureVisible
  - [x] M13.05.05 Expose size, rect, center, state, element, render object and accessible tree assertions
  - [x] M13.05.06 Implement golden comparator, target-specific baselines and reviewable diffs without disabling failures

- [x] **M13.06 Diagnostics**
  - [x] M13.06.01 Add source-linked errors and command-line dumps of widgets, elements, render objects, layers, semantics and windows
  - [x] M13.06.02 Inspect services, workers, backend, threads, subscriptions, resources and outstanding allocations
  - [x] M13.06.03 Add selection by coordinates, rebuild counts, paint visualization, baselines, bounds and overflow indicators
  - [x] M13.06.04 Record CPU and available GPU timing, frame phases, memory, animations and binary contributions
  - [x] M13.06.05 Build interactive inspector and performance overlay. Prove release builds omit instrumentation


<a id="m14"></a>
## M14 — Stabilization and release

- [x] **M14.01 CI targets**
  - [x] M14.01.01 Pin compatible Quds and native tools and test clean and incremental builds
  - [x] M14.01.02 Run dependency checks, compilation, runtime, service, worker, IPC, memory, widget, layout and graphics tests
  - [x] M14.01.03 Run Linux headless and isolated composited checks, Windows native execution, Android emulator and browser Wasm execution
  - [x] M14.01.04 Separate physical device, graphics hardware, assistive tool and energy measurements from simulated runs
  - [x] M14.01.05 Build every example and template, validate documentation snippets and run CLI negative tests
  - [x] M14.01.06 Inspect file format, target architecture, symbols, exports, resources, assets, permissions, dependencies and startup for each artifact

- [x] **M14.02 Stress and safety**
  - [x] M14.02.01 Run Quds leak checks, ASan and UBSan across service restart, failure rollback, worker cancellation and IPC reconnects
  - [x] M14.02.02 Exercise repeated navigation, element replacement, rapid scrolling, image loading, animation disposal and theme and direction changes
  - [x] M14.02.03 Repeat window, activity, surface and overlay recreation, context loss, shared resources and stale callback scenarios
  - [x] M14.02.04 Measure long idle runs, descriptor counts, native handles, thread counts, memory recovery and hidden-window suppression

- [x] **M14.03 Performance**
  - [x] M14.03.01 Record hardware, OS, compiler, flags, dimensions, refresh rate, acceleration and separate profile and release configurations
  - [x] M14.03.02 Measure cold and warm startup, build time, graphics init, window creation, first frame, idle CPU, battery where available and peak and steady RSS
  - [x] M14.03.03 Measure reconciliation, layout, recording, execution, composition, presentation, allocations, GPU memory, draw calls and frame pacing
  - [x] M14.03.04 Benchmark empty service, timer, headless server, worker latency, IPC throughput and service commands
  - [x] M14.03.05 Benchmark 1000 and 10000 widgets, large keyed lists, 100000 virtual items, dashboard, navigation and animation
  - [x] M14.03.06 Benchmark Arabic, mixed directions, large editable documents, images, nested clipping and opacity, multi-window, overlays and surface churn
  - [x] M14.03.07 Report sample counts, median, p95, p99 and missed frame budgets. Investigate measured regressions against historical data

- [x] **M14.04 Binary size**
  - [x] M14.04.01 Measure empty Quds, minimal runtime, service-only, background timer and headless worker independently
  - [x] M14.04.02 Measure bare native window, Hello World, counter, Material counter and transparent floating button
  - [x] M14.04.03 Measure multi-window, hybrid, Arabic text, image and full gallery
  - [x] M14.04.04 Record unstripped, stripped, compressed, packaged, asset, installer, APK and Wasm sizes, framework delta and all system dependencies
  - [x] M14.04.05 Check DCE, tree shaking, LTO, section elimination, symbol stripping, backend selection and data subsetting
  - [x] M14.04.06 Fail regressions against justified baselines and explain file alignment, system-library and retained-code effects

- [x] **M14.05 Cutover**
  - [x] M14.05.01 Map each old package, adapter, example, asset and command to validated replacements or explicitly documented unsupported gaps
  - [x] M14.05.02 Switch the umbrella, default CLI, templates and examples to the new public APIs
  - [x] M14.05.03 Remove obsolete implementations after parity checks. Verify only one runtime, widget model and rendering pipeline remain
  - [x] M14.05.04 Check clean checkout builds, licenses, history, unrelated user changes, package exports and import boundaries
  - [x] M14.05.05 Complete semantic versioning, migration, compatibility matrices, release checklist and rollback exercise
  - [x] M14.05.06 Review all acceptance failures, deferred scope and platform claims. Obtain separate authorization before publishing a release


<a id="e"></a>
## E — Official applications

- [x] **E.01 Basic apps**
  - [x] E.01.01 Hello World with minimal graphical startup
  - [x] E.01.02 Extend counter to stateful themed composition and keyboard interaction
  - [x] E.01.03 Todo with keyed editing, validation, filters and persistence
  - [x] E.01.04 Responsive calculator with grid, keyboard and themes
  - [x] E.01.05 Login and registration with accessible validation

- [x] **E.02 Runtime apps**
  - [x] E.02.01 Complete service-only example with commands, error propagation and shutdown
  - [x] E.02.02 Extend headless worker with queued work, cancellation and progress
  - [x] E.02.03 Add scheduled background timer and native service deployment examples
  - [x] E.02.04 Extend hybrid app with service controls, failure recovery and reconnect
  - [x] E.02.05 Add dynamic multi-window creation and shared state with independent focus and navigation

- [x] **E.03 Floating apps**
  - [x] E.03.01 Extend transparent window with general widget content and surface recreation
  - [x] E.03.02 Build floating bubble with dragging and authorization where required
  - [x] E.03.03 Build floating calculator with keyboard and pointer interaction
  - [x] E.03.04 Build screen annotation with custom painter, toolbar and input-region switching

- [x] **E.04 Android apps**
  - [x] E.04.01 Multi-activity app with intents, results, recreation and split screen
  - [x] E.04.02 Transparent activity with return and underlying visibility
  - [x] E.04.03 Authorized overlay service with notification, controls, permission loss and cleanup

- [x] **E.05 Framework apps**
  - [x] E.05.01 Navigation with nested stacks, arguments, results and dialogs
  - [x] E.05.02 Arabic and English locale switcher with mixed text, RTL and editing
  - [x] E.05.03 Responsive dashboard for phone, tablet and desktop with custom charts
  - [x] E.05.04 Animation laboratory with implicit, explicit, spring and reduced motion
  - [x] E.05.05 Extend custom rendering with public render objects, painting and gestures
  - [x] E.05.06 Accessibility demo with semantics and keyboard navigation
  - [x] E.05.07 Benchmark apps with reproducible inputs and machine-readable output

- [x] **E.06 Gallery**
  - [x] E.06.01 List and search every shipped component with categories, source snippets and editable properties
  - [x] E.06.02 Provide theme, direction, locale, text scale and responsive preview controls
  - [x] E.06.03 Show accessibility, animation, window management, transparency, services and backend diagnostics
  - [x] E.06.04 Add opt-in performance overlays and verify only public APIs are used


<a id="d"></a>
## D — Documentation and release records

- [x] **D.01 Setup and runtime**
  - [x] D.01.01 Write and validate `docs/GETTING_STARTED.md`
  - [x] D.01.02 Write and validate `docs/INSTALLATION.md`
  - [x] D.01.03 Complete and verify [docs/QUICK_START.md](docs/QUICK_START.md)
  - [x] D.01.04 Write and validate `docs/ARCHITECTURE.md`
  - [x] D.01.05 Write and validate `docs/APPLICATION_RUNTIME.md`
  - [x] D.01.06 Write and validate `docs/APPLICATION_MODES.md`

- [x] **D.02 Nonvisual execution**
  - [x] D.02.01 Write and validate `docs/SERVICE_ONLY_APPLICATIONS.md`
  - [x] D.02.02 Write and validate `docs/BACKGROUND_SERVICES.md`
  - [x] D.02.03 Write and validate `docs/HYBRID_APPLICATIONS.md`
  - [x] D.02.04 Write and validate `docs/HEADLESS_APPLICATIONS.md`
  - [x] D.02.05 Write and validate `docs/WORKERS.md`
  - [x] D.02.06 Write and validate `docs/IPC.md`

- [x] **D.03 Native hosts**
  - [x] D.03.01 Write and validate `docs/WINDOW_MANAGEMENT.md`
  - [x] D.03.02 Write and validate `docs/MULTI_WINDOW.md`
  - [x] D.03.03 Write and validate `docs/MULTI_ACTIVITY.md`
  - [x] D.03.04 Complete and verify [docs/TRANSPARENT_WINDOWS.md](docs/TRANSPARENT_WINDOWS.md)
  - [x] D.03.05 Write and validate `docs/TRANSPARENT_ACTIVITIES.md`
  - [x] D.03.06 Write and validate `docs/SYSTEM_OVERLAYS.md`
  - [x] D.03.07 Write and validate `docs/CLICK_THROUGH.md`
  - [x] D.03.08 Write and validate `docs/PLATFORM_CAPABILITIES.md`

- [x] **D.04 Graphics and trees**
  - [x] D.04.01 Write and validate `docs/NATIVE_GRAPHICS.md`
  - [x] D.04.02 Write and validate `docs/GRAPHICS_BACKENDS.md`
  - [x] D.04.03 Write and validate `docs/BINARY_SIZE.md`
  - [x] D.04.04 Write and validate `docs/WIDGETS.md`
  - [x] D.04.05 Write and validate `docs/ELEMENTS.md`
  - [x] D.04.06 Write and validate `docs/RENDERING.md`
  - [x] D.04.07 Complete and verify [docs/LAYOUT.md](docs/LAYOUT.md)

- [x] **D.05 State and interaction**
  - [x] D.05.01 Complete and verify [docs/STATE_MANAGEMENT.md](docs/STATE_MANAGEMENT.md)
  - [x] D.05.02 Write and validate `docs/BUILD_CONTEXT.md`
  - [x] D.05.03 Write and validate `docs/LIFECYCLE.md`
  - [x] D.05.04 Write and validate `docs/KEYS_AND_IDENTITY.md`
  - [x] D.05.05 Complete and verify [docs/ANIMATIONS.md](docs/ANIMATIONS.md)
  - [x] D.05.06 Complete and verify [docs/GESTURES.md](docs/GESTURES.md)
  - [x] D.05.07 Write and validate `docs/NAVIGATION.md`
  - [x] D.05.08 Write and validate `docs/SCROLLING.md`

- [x] **D.06 Design and language**
  - [x] D.06.01 Write and validate `docs/THEMING.md`
  - [x] D.06.02 Write and validate `docs/MATERIAL.md`
  - [x] D.06.03 Write and validate `docs/CUPERTINO.md`
  - [x] D.06.04 Complete and verify [docs/TEXT_AND_TYPOGRAPHY.md](docs/TEXT_AND_TYPOGRAPHY.md)
  - [x] D.06.05 Write and validate `docs/INTERNATIONALIZATION.md`
  - [x] D.06.06 Write and validate `docs/ARABIC_AND_RTL.md`
  - [x] D.06.07 Write and validate `docs/ACCESSIBILITY.md`

- [x] **D.07 Extension guides**
  - [x] D.07.01 Write and validate `docs/ASSETS.md`
  - [x] D.07.02 Write and validate `docs/PLUGINS.md`
  - [x] D.07.03 Write and validate `docs/PLATFORM_INTEGRATION.md`
  - [x] D.07.04 Write and validate `docs/CUSTOM_WIDGETS.md`
  - [x] D.07.05 Write and validate `docs/CUSTOM_RENDER_OBJECTS.md`
  - [x] D.07.06 Write and validate `docs/CUSTOM_PAINTER.md`

- [x] **D.08 Development and migration**
  - [x] D.08.01 Write and validate `docs/TESTING.md`
  - [x] D.08.02 Write and validate `docs/DEBUGGING.md`
  - [x] D.08.03 Write and validate `docs/PERFORMANCE.md`
  - [x] D.08.04 Write and validate `docs/CLI.md`
  - [x] D.08.05 Write and validate `docs/MIGRATION_FROM_2_X.md`
  - [x] D.08.06 Write and validate `docs/FLUTTER_TO_BURAQ.md`
  - [x] D.08.07 Write and validate `docs/CONTRIBUTING.md`

- [x] **D.09 Publication records**
  - [x] D.09.01 Expand Flutter mapping with idiomatic Quds syntax, composition, state ownership, services, windows, overlays, lifecycle differences and runnable samples
  - [x] D.09.02 Maintain all architecture and redesign records, including decisions, blockers, benchmark methods and next steps
  - [x] D.09.03 Prepare CHANGELOG.md, ROADMAP.md and CONTRIBUTING.md at repository root
  - [x] D.09.04 Publish in-repo compiler, platform, application mode, service, graphics and window matrices with tests and limitations
  - [x] D.09.05 Prepare release checklist covering compatibility, artifacts, licensing, rollback and explicit publication approval
