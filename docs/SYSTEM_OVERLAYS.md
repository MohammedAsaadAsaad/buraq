# System Overlays

System overlays (`WindowRole.overlay`) are kept distinct from in-tree overlays and standard windows. On Linux X11, composited alpha + native `XShape` input regions are verified in `tests/composited.sh`. Android `TYPE_APPLICATION_OVERLAY` is deferred (`[-]`) under **M10.03**.
