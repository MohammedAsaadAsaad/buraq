# Changelog — Buraq 3.0

## [3.0.0-dev] — `buraq-3` branch (Linux x86_64 verified)
- **M1 Foundation & Geometry**: `Offset`, `Size`, `Rect`, `RRect`, `RelativeRect`, `EdgeInsets`, `BoxConstraints`, `Matrix4`, `ValueNotifier<T>`, `ChangeNotifier`, `SlotId`, `IdAllocator`, `Key`.
- **M2 Runtime, Services & IPC**: `Application`, `Service`, `AppConfig`, `ApplicationMode`, `ExitPolicy`, `TaskScheduler`, `WorkerPool`, `IpcChannel` (`service_only` = 26,832 B, `libc.so.6` only).
- **M3 Native Graphics**: Cairo/Pango `Canvas`, `Fonts`, `Paint`, `CustomPainter`, `PictureRecorder`, `Layer`, `PictureCache`, `BackendCapabilities`, `SurfaceLifecycle`.
- **M4 Windows & Transparency**: X11 multi-window, ARGB alpha compositing, native `XShape` click-through, and cross-platform `WindowManager`.
- **M5–M6 Kernel, Layout & Painting**: Immutable `Widget`, persistent `Element`, `RenderBox`, `FramePipeline`, Flex/Stack/Wrap/Table/Flow, transforms, clipping, and visibility.
- **M7 Input, Focus & Motion**: Pointer routing, `GestureArena`, `FocusScope`/`FocusNode`, keyboard traversal, curves, `DoubleTween`, `SpringSimulation`.
- **M8 Multilingual Text & Editing**: `TextStyle`, `TextSpan`, `TextPainter` (wrapping, ellipsis, RTL hit-testing), `TextEditingController` (IME composing, undo/redo, obscure), `Locale`, `LocalizationCatalog` with Arabic/English pluralization.
- **M9 Scrolling & Navigation**: `VirtualListViewport` (100k items), `ScrollController` (clamping/bouncing/fling), `Navigator` (PopScope guards, replacement, `pop_until`).
- **M11 Design Systems, Forms & Semantics**: `ThemeData`, `ColorScheme`, `FormController`, `MediaQueryData`, `SemanticsOwner`.
- **M12 Plugins, Platform Services & Assets**: Headless `PluginRegistry`, `ClipboardService`, `AssetBundle`, `BoundedCache`.
- **M13 CLI & Testing**: `buraq_cli` v3.0.0, `WidgetTester`, `TreeInspector`.
- **Enums everywhere**: All options, modes, and states use strongly-typed Quds `enum`s.
