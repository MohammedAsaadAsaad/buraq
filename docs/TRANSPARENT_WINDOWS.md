# Transparent X11 windows

Run `(cd examples/transparent_window && quds run src/main.quds)` from the
repository root after [setup](QUICK_START.md). Drag the bilingual handle
to reposition it within the window. Tap to dismiss it.

The example needs an ARGB visual, a running compositor and X Shape 1.1.
An X11 window manager may supply its own decorations. The example opens
an ordinary 480 by 300 client window with a transparent background.

## Fullscreen control

From the repository root, run

```sh
(cd examples/transparent_window && BURAQ_FULLSCREEN=1 quds run src/main.quds)
```

The handle expands over 600 ms. Set `BURAQ_REDUCED_MOTION=1` to start at
full width. This example setting is explicit. Desktop accessibility
preferences are not detected automatically.

`Window.open_fullscreen_overlay` covers the default X screen as reported
at creation. It uses an unmanaged X11 override-redirect window and checks
the compositor selection before mapping. It starts with an empty X Shape
input region. This mode provides no guarantee of permanent stacking above
other windows. Monitor hotplug, Wayland and Android overlays are separate
capabilities.

The example uses [monotonic deadlines](ANIMATIONS.md) during the entrance
and waits indefinitely for input afterward. Tap the handle to exit.


The handle uses the regular widget tree. Placement gives the offset and
size inside the allocated slot. The view constrains the dimensions to the
remaining space. Fill takes RGBA components in the range zero to one.
The X11 painter clips each label to its own layout bounds.

The app applies the same integer rectangle to Window.input_region after
presentation. This is a separate native request. Visual transparency alone
does not route clicks through to underlying windows. The example checks
whether the region operation is available. X11 protocol errors may arrive
asynchronously.

Run tests/composited.sh for the isolated integration test. It samples
composited pixels during a native drag, checks pointer routing at both
positions after release and taps the moved handle to close.
