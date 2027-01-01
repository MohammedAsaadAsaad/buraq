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
xcompmgr -n &
manager=$!
tests/check.sh --windows
kill -0 "$server" "$manager"
timeout 5 "$tmp/overlay"
