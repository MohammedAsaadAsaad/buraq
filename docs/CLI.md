# Buraq 3.0 CLI (`buraq_cli`)

The Buraq CLI is written in 100% pure Quds at `tools/buraq_cli/src/main.quds`.

## Building
```bash
cd tools/buraq_cli
quds build src/main.quds -o /tmp/buraq_cli
```

## Commands
- `buraq --version` — Prints `buraq 3.0.0 (<os>/<arch>)`.
- `buraq doctor` — Inspects Quds compiler, native C toolchain, cross-toolchains, and Linux desktop graphics readiness.
- `buraq setup` — Generates OS-tailored environment setup scripts.
- `buraq create <name>` — Scaffolds a new Buraq project.
- `buraq build <target>` — Builds the project for the requested target.
