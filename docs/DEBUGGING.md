# Debugging

Use `ui.inspect_view(view, ui.DiagnosticLevel.detailed)` for element/mount tree snapshots, and run `quds run src/main.quds --no-cache --sanitize --leak-check` to catch memory errors and leaks under ASan/LSan.
