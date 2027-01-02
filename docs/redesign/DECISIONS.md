# Decisions

Keep runtime imports independent from native views. Use monotonic deadlines and structured shutdown. Choose Cairo and Pango for initial Linux drawing. Preserve keyed identity using sibling maps. Keep compiler fixes general-purpose. See the architecture notes for ownership and evidence.

## X11 fullscreen floating control

Use a separate opt-in override-redirect mode over the default X screen.
Check compositor selection ownership and install an empty input region before
mapping. Keep ordinary window creation independent of compositor availability.
The example updates its rectangular input region after drawing. Those X11
requests are separate and cannot guarantee atomic presentation. Compositor
loss after startup remains unhandled.

Animation controllers accept monotonic milliseconds from their owner.
No worker or frame loop is created by importing the view package. This
allows deterministic timing tests and lets the X11 wait set sleep indefinitely
after completion. Native refresh synchronization remains open.
