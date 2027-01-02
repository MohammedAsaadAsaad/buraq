# Buraq 3 development preview

Use Quds commit `2ac774c` on branch `buraq-3` for generic reference classes and specialized closures. With both checkouts side by side, run from the Buraq root on Linux x86-64.

```sh
make -C ../quds build
export QUDS_HOME="$(cd ../quds && pwd)"
export PATH="$QUDS_HOME/build:$PATH"
tests/check.sh --headless
tests/check.sh
tests/check.sh --windows
```

The first command group needs GCC, sanitizer runtimes, binutils and standard Linux utilities. The default suite adds ImageMagick convert and the shared libraries listed in [Native graphics](architecture/NATIVE_GRAPHICS.md). The final invocation requires an X server with depth 32 TrueColor and Shape 1.1. Use an isolated display for integration tests.

Run a finite service with `(cd examples/service_only && quds run src/main.quds)`. It emits three ticks, then stops itself. The worker example uses Quds channels directly. The custom rendering example writes buraq.png to the current directory. Multi-window and hybrid examples are short automated demonstrations and exit on their own.

Use the example manifests for imports. The old umbrella and CLI still target the historical showcase. See [progress](redesign/PROGRESS.md) before choosing APIs.

Run the interactive two-window counter with `(cd examples/counter && quds run src/main.quds)`. Click either window to increment both counts. Close both to exit. The --windows test uses Python 3 and xwininfo on an isolated Xvfb display without a window manager. Keep other applications off this test display.

For the complete Linux check use `tests/composited.sh`. Install Xvfb, xcompmgr, xwininfo and libXtst.so.6 in addition to the dependencies above. The script allocates an isolated display, runs the window suite and checks composited pixels and XTest pointer routing. Run the overlay fixture only through this script.

Try the [transparent X11 control](TRANSPARENT_WINDOWS.md) to exercise drag handling and native click-through.
