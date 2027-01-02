# Click-Through

Buraq 3.0 derives native input regions from layout bounds using `InputRegionPolicy` (`normal`, `ignore_all`, `interactive`, `visible_content`, `custom`) without pixel readback. Verified on Xvfb + xcompmgr via `tests/drag_x11.py` and `tests/composited.sh`.
