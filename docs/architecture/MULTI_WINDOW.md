# Linux window lifetime

Each Window owns an X connection, colormap, XID, Canvas and View. open requests a TrueColor visual of depth 24 or 32. The alpha flag requests the latter. Actual desktop transparency also requires a compatible visual and compositor. input_region uses ShapeInput rectangles. A zero dimension requests empty input. Coordinates are native pixels.

close unmounts the view before disposing the context, surface, window, colormap and connection. A second close is harmless. Reopening creates a fresh view. Compositor discovery, keyboard handling and asynchronous X error reporting are outstanding.

On Linux little-endian LP64, drain next_event in bounded batches, redraw damaged views and reset the wait set. Call prepare on every open window before blocking. If any returns true, drain again immediately. Otherwise pass the remaining service timeout to wait_ms, or -1 for input only. The current wait set accepts 63 external descriptors plus one owned eventfd. Join workers before disposal. A close request disposes the corresponding window.
