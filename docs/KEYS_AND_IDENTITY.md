# Keys and Identity

`buraq_state` provides `KeyKind` (`local`, `unique`, `global`), `Key`, `SlotId`, and `IdAllocator` with generation checks. `buraq_view` reconciles keyed children in linear time, preserving `Element` and `RenderBox` identity across reorders and rejecting duplicate sibling keys.
