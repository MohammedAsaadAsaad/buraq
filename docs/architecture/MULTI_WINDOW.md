# Linux window lifetime

Each Window owns an X connection, colormap, XID, Canvas and View. open requests a TrueColor visual of depth 24 or 32. The alpha flag requests the latter. Actual desktop transparency also requires a compatible visual and compositor. input_region uses ShapeInput rectangles. A zero dimension requests empty input. Coordinates are native pixels.

close unmounts the view before disposing the context, surface, window, colormap and connection. A second close is harmless. Reopening creates a fresh view. Native event dispatch, compositor discovery, keyboard handling and asynchronous X error reporting are outstanding.
