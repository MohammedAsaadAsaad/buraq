# Directional layout

Call `view.set_direction(ui.RTL)` or `view.set_direction(ui.LTR)` before
the next layout. LTR is the default. A change cancels active pointer input
and invalidates only that view. Calling the setter again with the same
direction is harmless. Invalid values and disposed views return false.

Rows assign logical child zero to the rightmost slot in RTL. Columns keep
their vertical order. Keys, subscriptions and paint order stay in logical
order. Hit tests use the new bounds after layout. For example, in a 200-unit
row with two children, x=100 belongs to the right-hand child in either mode.

`ui.Placement(5, 0, 20, 10)` uses a physical left inset. Pass `ui.START`
or `ui.END` as the fifth argument to measure from the corresponding reading
edge. This affects box positioning. Pango still resolves paragraph content
and shapes Arabic text independently.
