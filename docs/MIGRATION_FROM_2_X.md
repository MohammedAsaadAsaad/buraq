# Migration from Buraq 2.x

- All option constants (`const int`) are now strongly-typed Quds `enum`s (`TextDirection`, `WidgetKind`, `ServiceEvent`, `WindowEvent`, `WaitResult`, etc.).
- Non-graphical services live in `buraq_runtime` with zero UI/graphics imports.
- Reactive state uses generic `ValueNotifier<T>` and `ChangeNotifier` in `buraq_state`.
