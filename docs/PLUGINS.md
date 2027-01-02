# Plugins

`PluginRegistry` in `buraq_runtime` registers `PluginDescriptor` entries by `PluginScope` (`application`, `service`, `window`), initializes on demand, rejects display-requiring plugins in headless mode (`PluginStatus.unsupported`), and disposes cleanly.
