# Getting Started with Buraq 3.0

Buraq 3.0 is a pure-Quds native application framework supporting headless services, multi-window desktop apps, transparent overlays, and first-class Arabic/RTL text.

## Prerequisites (Linux x86_64)
- Quds compiler (`buraq-3` branch, `2ac774c` or later) built at `$QUDS_HOME/build/quds`
- For GUI examples: X11, Cairo, Pango, and `pkg-config`
- For service-only / headless apps: **zero graphics libraries required** (links only `libc.so.6`)

## Quick Verification
```bash
export QUDS_HOME="/path/to/quds"
export PATH="$QUDS_HOME/build:$PATH"

# Headless & sanitizer checks
tests/check.sh --headless

# Isolated Xvfb + xcompmgr composited checks
tests/composited.sh
```
