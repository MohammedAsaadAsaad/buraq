# Replacement policy

Retire historical code only when the corresponding native behavior has a working replacement and regression test. Keep the original showcase buildable while new examples depend exclusively on new packages. Switch the umbrella and CLI together after platform routing and template tests pass. Remove obsolete dependencies, embedded resources and duplicate packages at cutover. Preserve license information and the baseline tag.
