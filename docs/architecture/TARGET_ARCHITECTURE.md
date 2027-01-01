# Application ownership

An application owns services. Graphical hosts opt into views, each with independent configurations, persistent elements and render boxes. The window adapter traverses boxes and sends operations to Canvas. Keep native calls below that boundary. The hybrid example owns its service independently of the window and manually pumps deadlines. Replace timed presentation with a native event wait before interactive use.
