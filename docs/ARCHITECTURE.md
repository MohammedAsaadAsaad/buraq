# Buraq 3.0 Architecture

Buraq 3.0 separates application lifetime, reactive state, geometry, view trees, native graphics, and platform windows into independent Quds packages:

- `buraq_geometry`: `Offset`, `Size`, `Rect`, `RRect`, `EdgeInsets`, `BoxConstraints`, `Matrix4`.
- `buraq_state`: `ValueNotifier<T>`, `ChangeNotifier`, `SlotId`, `IdAllocator`, `Key`.
- `buraq_runtime`: `Application`, `Service`, `WorkerPool`, `IpcChannel`, `TaskScheduler`, `PluginRegistry`, `AssetBundle`, `BoundedCache`. Zero UI/graphics imports.
- `buraq_view`: Immutable `Widget`, persistent `Element`, `RenderBox`, `View`, `FramePipeline`, `WindowManager`, layout (Flex/Stack/Wrap/Table/Flow), `GestureArena`, `FocusScope`, `TextPainter`, `TextEditingController`, `Locale`/`LocalizationCatalog`, `VirtualListViewport`, `ScrollController`, `Navigator`, `ThemeData`, `FormController`, `MediaQueryData`, `SemanticsOwner`, `WidgetTester`.
- `buraq_graphics`: Cairo/Pango `Canvas`, `Fonts`, `Paint`, `CustomPainter`, `PictureRecorder`, `Layer`, `PictureCache`, `SurfaceLifecycle`.
- `buraq_window_linux` & `buraq_wait_linux`: Native X11 windows, transparent ARGB surfaces, input-region click-through, and epoll/poll event waiting.

All options, modes, and states across every package use strongly-typed Quds `enum`s.
