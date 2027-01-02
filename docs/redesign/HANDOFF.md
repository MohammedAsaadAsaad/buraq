# Buraq 3.0 continuation prompt

Copy the instructions below into a coding agent with access to the two repositories.

---

Continue implementing Buraq 3.0 directly in MohammedAsaadAsaad/buraq and make incremental general-purpose compiler changes in MohammedAsaadAsaad/quds only when necessary. Both repositories use the remote branch buraq-3. Work autonomously through coherent implementation checkpoints. Start with code and tests after reading the handoff. Do not stop at a plan.

## Establish the current state

1. Read applicable AGENTS.md files, inspect git status, remotes, branches and recent history in both checkouts. Preserve uncommitted work. Use sibling directories named buraq and quds. Local branches may be named work. Compare HEAD to origin/buraq-3 before editing. Never reset, force-push or overwrite divergent work.
2. Read Buraq TODO.md, docs/redesign/NEXT_SESSION.md, PROGRESS.md, TEST_RESULTS.md, BLOCKERS.md, DECISIONS.md and BINARY_SIZE_BASELINE.md under docs/redesign. Read docs/QUICK_START.md and the relevant docs/architecture records. Use the latest verified checkpoint. Avoid repeating the historical audit. The recovery tag is baseline-before-buraq3.
3. At this handoff the latest implementation commits were Buraq f2f8575 and Quds 2ac774c. Later tracker commits are expected. If the work has advanced, follow the current resume line and avoid duplicating finished tasks.

## First implementation checkpoint

Start at M6.01.01 in TODO.md. Inspect packages/buraq_view/src/lib.quds, packages/buraq_geometry/src/lib.quds, packages/buraq_window_linux/src/lib.quds and tests/view/src/main.quds. The current renderer uses equal row and column slots. The same widget configuration can be mounted in two views. Logical child identity, listener ownership and visual position are distinct.

- Write failing tests for two views sharing a keyed row. Use a 200 by 100 row with two children. The first logical child starts at x=0 in LTR and x=100 in RTL. Verify boundary taps at x=99 and x=100, nested rows, unchanged column order and stable keys.
- Add per-view text direction with LTR default. Mirror horizontal slot positions without reversing child lists. Keep physical offsets physical. Changing direction should invalidate only the affected view, cancel obsolete pointer interactions and preserve shared ValueNotifier<T> subscriptions. Check rebuild and layout counters.
- Run the headless and isolated native suites. Update TODO.md and evidence, commit and push the verified checkpoint before moving on.
- Continue M6.02 with injectable text metrics, deterministic fake measurements and Linux Pango baseline integration. Keep buraq_view independent of native graphics. Then address unfinished prerequisites and continue the remaining milestones, examples and docs in TODO.md.

## Build and verify

From the Buraq root on Linux with sibling repositories, use the following commands. Inspect scripts first. Install missing tools as appropriate for the host.

```sh
export QUDS_HOME="$(cd ../quds && pwd)"
export PATH="$QUDS_HOME/build:$PATH"
make -C "$QUDS_HOME" build
(cd tests/view && quds run src/main.quds --no-cache --sanitize --leak-check)
tests/check.sh --headless
tests/composited.sh
```

The composited script creates a private Xvfb display. Use that script for native input injection, never a user's live desktop. It needs Xvfb, xcompmgr, xwininfo, Python 3, ImageMagick, XTest, X Shape, Cairo, Pango and the toolchain in QUICK_START.md. Do not depend on temporary paths from a previous session. If a host is unavailable, record the exact failure and keep working on independent tasks. For Quds changes, provide a minimal reproducer, add positive and negative conformance and runtime tests, run make -C "$QUDS_HOME" -j3 test, then validate Buraq again.

## Engineering constraints

- Implement framework behavior in pure Quds with native AOT and deterministic ownership. Keep generated platform entry glue minimal. Use native OS graphics, text and image services through lightweight adapters. No bundled graphics engine, managed runtime, handwritten C/C++ framework or Flutter dependency.
- Maintain one coherent runtime and UI architecture. The legacy umbrella and showcase still exist. Replace each historical capability and verify it before retiring that code. Preserve assets, licenses, Git history and unrelated work. No empty APIs or compatibility wrappers.
- Keep services and workers independent of UI, display servers and frame clocks. Keep views, activities, surfaces and service lifetimes separate. Support Arabic and multilingual content from the start. Respect OS permissions and background rules.
- Keep widgets immutable, elements persistent and render objects responsible for layout and paint. Preserve generic ValueNotifier<T> and typed bindings. Avoid framework-specific compiler logic. Track resource lifetimes, cancellation, idle behavior and binary size.
- The prior Linux validation used Xvfb and xcompmgr. Windows, Android, browser execution, real desktop composition and GPU performance require separate evidence. Never report compilation as runtime verification or weaken a failing test.

## Progress and delivery

For each checkpoint update task IDs and the resume line in TODO.md, the redesign records, affected guides and tests. Record commands, pass/fail results, platform gaps, memory diagnostics and measured size changes. Commit only relevant files. The owner requested continuous pushes to buraq-3. With authorized credentials, push each tested checkpoint using git push origin HEAD:refs/heads/buraq-3 and compare git rev-parse HEAD with git ls-remote origin refs/heads/buraq-3. Never publish a release. If pushing is unavailable, retain local commits and report the blocker. At session limits leave a buildable checkpoint and update NEXT_SESSION.md with exact remaining tasks.
