# Transparent X11 windows

Run `(cd examples/transparent_window && quds run src/main.quds)` from the
repository root after [setup](QUICK_START.md). Drag the bilingual handle
to reposition it within the window. Tap to dismiss it.

The example needs an ARGB visual, a running compositor and X Shape 1.1.
An X11 window manager may supply its own decorations. The example opens
an ordinary 480 by 300 client window with a transparent background.
It does not request fullscreen or a privileged overlay.

The handle uses the regular widget tree. Placement gives the offset and
size inside the allocated slot. The view constrains the dimensions to the
remaining space. Fill takes RGBA components in the range zero to one.
A background rectangle does not clip overflowing text.

The app applies the same integer rectangle to Window.input_region after
presentation. This is a separate native request. Visual transparency alone
does not route clicks through to underlying windows. The example checks
whether the region operation is available. X11 protocol errors may arrive
asynchronously.

Run tests/composited.sh for the isolated integration test. It samples
composited pixels during a native drag, checks pointer routing at both
positions after release and taps the moved handle to close.
