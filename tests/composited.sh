#!/usr/bin/env bash
# Always allocate a private display. Never inject XTest input into the caller's session.
set -euo pipefail
cd "$(dirname "$0")/.."
export QUDS_HOME="${QUDS_HOME:-$(cd ../quds && pwd)}"
tmp=$(mktemp -d)
cleanup() {
  if [[ -n ${manager:-} ]]; then kill "$manager" 2>/dev/null || true; fi
  if [[ -n ${server:-} ]]; then kill "$server" 2>/dev/null || true; fi
  wait || true
  rm -rf "$tmp"
}
trap cleanup EXIT
(cd tests/overlay && "$QUDS_HOME/build/quds" build src/main.quds --no-cache -o "$tmp/overlay")
Xvfb -displayfd 3 -screen 0 1024x768x24 -nolisten tcp 3>"$tmp/display" &
server=$!
for i in {1..100}; do
  if grep -qE '^[0-9]+$' "$tmp/display"; then break; fi
  sleep 0.05
done
grep -qE '^[0-9]+$' "$tmp/display"
export DISPLAY=":$(cat "$tmp/display")"
# Short-lived lifecycle fixtures do not require a compositor. Start it only
# for the pixel and input assertions, and wait for selection ownership.
tests/check.sh --windows
xcompmgr -n &
manager=$!
python3 - <<'CHECK'
import ctypes as c
import time

x = c.CDLL("libX11.so.6")
x.XOpenDisplay.restype = c.c_void_p
display = c.c_void_p(x.XOpenDisplay(None))
if not display:
    raise SystemExit("Xvfb unavailable")
x.XInternAtom.restype = c.c_ulong
atom = c.c_ulong(x.XInternAtom(display, b"_NET_WM_CM_S0", 0))
for _ in range(100):
    if x.XGetSelectionOwner(display, atom):
        break
    time.sleep(0.02)
else:
    raise SystemExit("compositor did not acquire screen 0")
x.XCloseDisplay(display)
CHECK
kill -0 "$server" "$manager"
timeout 5 "$tmp/overlay"
(cd examples/transparent_window && "$QUDS_HOME/build/quds" build src/main.quds --no-cache --release -o "$tmp/transparent_window")
stat -c '%n %s bytes' "$tmp/transparent_window"
BURAQ_FULLSCREEN=0 python3 tests/drag_x11.py "$tmp/transparent_window"
BURAQ_FULLSCREEN=1 BURAQ_REDUCED_MOTION=0 python3 tests/drag_x11.py "$tmp/transparent_window"
BURAQ_FULLSCREEN=1 BURAQ_REDUCED_MOTION=1 python3 tests/drag_x11.py "$tmp/transparent_window"
