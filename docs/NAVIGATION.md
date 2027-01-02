# Navigation

`Navigator` in `buraq_view` manages `RouteEntry` stacks with `RouteKind` (`page`, `modal`, `popup`, `dialog`) and `RouteLifecycle` (`created`, `active`, `obscured`, `popped`) enums, supporting `push`, `pop`, `maybe_pop` (`can_pop_guard` / PopScope), `push_replacement`, and `pop_until`.
