#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
export QUDS_HOME="${QUDS_HOME:-$(cd ../quds && pwd)}"
q="$QUDS_HOME/build/quds"
out=$(mktemp -d)
trap 'rm -rf "$out"' EXIT
export XDG_CACHE_HOME="$out/cache"
for suite in runtime state view wait; do
  (cd "tests/$suite" && timeout 30 "$q" run src/main.quds --no-cache --sanitize --leak-check)
done
build_example() {
  (cd "examples/$1" && "$q" build src/main.quds --no-cache --release -o "$out/$1")
  stat -c '%n %s bytes' "$out/$1"
}
for name in service_only headless_worker; do
  build_example "$name"
  readelf -d "$out/$name" > "$out/deps"
  (cd "examples/$name" && "$q" emit-c src/main.quds -o "$out/source.c")
  cat "$out/source.c" >> "$out/deps"
  if grep -Ei 'lib(X11|wayland|GL|EGL|cairo|pango|gtk)|quds_(cls|cm)_(View|Window|Canvas|Widget)' "$out/deps"; then
    exit 1
  fi
done
(
  unset DISPLAY WAYLAND_DISPLAY
  "$out/service_only" > "$out/ticks" &
  pid=$!
  sleep 0.05
  cat "/proc/$pid/maps" > "$out/maps"
  ! grep -Ei 'lib(X11|wayland|GL|EGL|cairo|pango|gtk)' "$out/maps" || exit 1
  wait "$pid"
  diff -u <(printf 'tick 1\ntick 2\ntick 3\n') "$out/ticks"
  test "$("$out/headless_worker")" = 42
)
if [[ ${1:-} == --headless ]]; then
  echo 'Graphics explicitly skipped'
  exit 0
fi
build_example custom_rendering
(
  cd "$out"
  ./custom_rendering
  test "$(convert buraq.png -format '%[fx:p{0,0}.a==0&&p{10,10}.a>0.49&&p{10,10}.a<0.51&&maxima.a>0.9]' info:)" = 1
)
build_example counter
if [[ ${1:-} == --windows ]]; then
  (cd tests/windows && "$q" build src/main.quds --no-cache -o "$out/events")
  timeout 5 "$out/events"
  python3 tests/counter_x11.py "$out/counter"
else
  echo "SKIP interactive X11 checks (use --windows on isolated Xvfb)"
fi
for name in multi_window hybrid_application; do
  build_example "$name"
  if [[ ${1:-} == --windows ]]; then
    timeout 5 "$out/$name"
  else
    echo "SKIP $name execution (use --windows with an X server)"
  fi
done
