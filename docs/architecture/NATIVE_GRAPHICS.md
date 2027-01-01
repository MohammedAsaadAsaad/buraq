# Linux graphics decision

The current adapter uses GNU linker soname selection for libcairo.so.2, libpangocairo-1.0.so.0, libpango-1.0.so.0 and libgobject-2.0.so.0. Xlib presentation adds libX11.so.6 and libXext.so.6. System font availability controls glyph fallback. Cairo ARGB32 handles premultiplication. CLEAR removes prior content before OVER. Pango draws UTF-8 with byte lengths.

Cairo avoids an embedded rasterizer and supports offscreen tests. GPU acceleration, frame throughput and comparative cost against EGL are unmeasured. Separate the Linux implementation behind target dependencies before adding Direct2D, Android Canvas and browser Canvas adapters.
