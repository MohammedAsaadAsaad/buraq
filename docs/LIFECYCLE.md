# Lifecycle

Buraq 3.0 separates application (`Application`), service (`ServiceEvent`), window (`WindowState`), surface (`SurfaceState`), route (`RouteLifecycle`), and frame (`FramePhase`) lifecycles. Disposing a `View` unmounts every `Element` and cancels all `ValueNotifier<T>` subscriptions.
