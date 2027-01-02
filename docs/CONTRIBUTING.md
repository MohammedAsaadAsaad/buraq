# Contributing to Buraq 3.0

1. Work on the `buraq-3` branch.
2. Use real Quds `enum`s for all options, modes, and states (no raw `const int` options).
3. Keep `buraq_runtime`, `buraq_state`, and `buraq_geometry` free of UI/graphics imports.
4. Run `tests/check.sh --headless`, `--sanitize --leak-check`, and `tests/composited.sh` before committing.
5. Never claim unverified platform support.
