# Testing Buraq 3.0

Buraq 3.0 provides both automated shell harnesses and an in-process pure-Quds `WidgetTester`.

## Running Test Suites
```bash
# Headless unit tests + service_only / headless_worker binary size checks
tests/check.sh --headless

# AddressSanitizer + LeakSanitizer checks (0 leaks required)
(cd tests/state   && quds run src/main.quds --no-cache --sanitize --leak-check)
(cd tests/runtime && quds run src/main.quds --no-cache --sanitize --leak-check)
(cd tests/view    && quds run src/main.quds --no-cache --sanitize --leak-check)
(cd tests/wait    && quds run src/main.quds --no-cache --sanitize --leak-check)

# Isolated Xvfb + xcompmgr composited graphics, multi-window & transparent drag tests
tests/composited.sh
```

## WidgetTester & Diagnostics
Use `ui.WidgetTester` (`pump_widget`, `pump`, `pump_and_settle`, `tap_at`, `find_by_key`, `find_by_text`, `dispose`) and `ui.inspect_view(view, ui.DiagnosticLevel.detailed)` for deterministic headless widget tests.
