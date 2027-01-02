# Build Context

Each `View` owns an isolated `Element` tree, layout pass, and reactive subscription set. Builders (`layout_builder`, `orientation_builder`) receive explicit constraints and direction without global mutable singletons.
