# New dependency graph

- service_only → buraq_runtime → std/time
- headless_worker → Quds channels and threads
- buraq_view → buraq_geometry
- custom_rendering → buraq_graphics → shared Cairo and Pango
- multi_window → Linux window adapter → view and graphics
- hybrid_application → Linux window adapter and runtime

Keep all three graphical branches out of service manifests. The test runner checks generated code, ELF dependencies and live mappings.
