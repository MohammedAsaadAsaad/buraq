# Buraq 3.0 progress

- [x] Quds generic reference classes with explicit type arguments (bc06234)
- [x] Migrate observable state and reactive label bindings to generic values (Quds ee5b2fd, tests/state and tests/view)

**Next — directional layout and text baselines.** Follow [checkpoint history](https://github.com/MohammedAsaadAsaad/buraq/commits/buraq-3/TODO.md) and [test evidence](docs/redesign/TEST_RESULTS.md). Checked items have passing tests. Each implementation checkpoint updates this file before push.

## Verified baseline

- [x] Record historical baseline and fix Quds interpolation ownership and class lists
- [x] Run a service without a display, inspect dependencies and live mappings
- [x] Exercise worker cancellation, dependency ordering, rollback and repeated shutdown
- [x] Preserve keyed sibling identity and test basic layout and removal
- [x] Draw native text and verify offscreen alpha
- [x] Create and reopen X11 windows while a timer service continues

## Current work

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

## Remaining milestones

- [ ] 0–2 — Finish platform audit, foundation, scoped workers, IPC and native service adapters
- [ ] 3–5 — Graphics adapters, window lifecycle, stateful elements and inherited dependencies
- [ ] 6–7 — Constraint layout, painting invalidation, gestures and animation
- [ ] 8–9 — Arabic editing, IME, virtualized scrolling and navigation
- [ ] 10 — Android activities, services and authorized overlays
- [ ] 11–12 — Design systems, accessibility, plugins, assets and gallery
- [ ] 13 — CLI, templates, tooling and development reload
- [ ] 14 — Cross-platform validation, size and performance checks, CI and legacy removal

[Build instructions](docs/QUICK_START.md) · [Roadmap](docs/architecture/IMPLEMENTATION_ROADMAP.md) · [Resume](docs/redesign/NEXT_SESSION.md)
