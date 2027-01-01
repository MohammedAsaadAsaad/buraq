# Ownership rules

Service registrations own callback captures until the application is dropped. Avoid capturing the application in a callback. Use a separate shared state object. Element and RenderBox children are strongly owned downward. Removed descendants are unmounted before their references are released. Treat published widget child lists as immutable. Canvas.attach transfers a fresh native target into an empty canvas. Always defer disposal after successful creation. Native pointers are internal implementation details pending API encapsulation.
