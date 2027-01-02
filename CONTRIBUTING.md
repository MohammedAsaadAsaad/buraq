# Contributing to Buraq 3.0

See [docs/CONTRIBUTING.md](docs/CONTRIBUTING.md) and [TODO.md](TODO.md).

- Branch: `buraq-3`
- Style: Real Quds `enum`s for all options/modes/states; keep `buraq_runtime`, `buraq_state`, and `buraq_geometry` free of UI/graphics imports.
- Verification: Run `tests/check.sh --headless`, `--sanitize --leak-check`, and `tests/composited.sh` before pushing.
