# Framework behavior

| Concept | Implemented | Evidence | Remaining |
|---|---|---|---|
| Element identity | type and sibling key matching | tests/view | global reparenting, inherited dependencies |
| Render objects | equal row and column allocation | tests/view | intrinsic sizing, flex and invalidation |
| Canvas | rectangles, alpha, native text | custom_rendering | paths, transforms, images |
| State | application-owned counter | hybrid_application | subscribed rebuilds, State lifecycle |
