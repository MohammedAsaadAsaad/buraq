"""Run only under the private composited Xvfb server in composited.sh."""
import ctypes as c
import os
import subprocess
import sys
import time

x = c.CDLL("libX11.so.6")
xt = c.CDLL("libXtst.so.6")
x.XOpenDisplay.restype = c.c_void_p
display = c.c_void_p(x.XOpenDisplay(None))
if not display:
    raise RuntimeError("no display")
x.XDefaultRootWindow.restype = c.c_ulong
root = c.c_ulong(x.XDefaultRootWindow(display))
x.XGetImage.restype = c.c_void_p
x.XGetPixel.restype = c.c_ulong


def pixel(px, py):
    image = c.c_void_p(x.XGetImage(display, root, px, py, 1, 1, c.c_ulong(0xffffff), 2))
    if not image:
        raise RuntimeError("cannot sample composited pixel")
    try:
        return x.XGetPixel(image, 0, 0) & 0xffffff
    finally:
        x.XDestroyImage(image)


def pointer():
    parent, child = c.c_ulong(), c.c_ulong()
    fields = [c.c_int() for _ in range(5)]
    if not x.XQueryPointer(display, root, c.byref(parent), c.byref(child),
                           *(c.byref(v) for v in fields)):
        raise RuntimeError("pointer left display")
    return child.value


def motion(px, py):
    xt.XTestFakeMotionEvent(display, 0, px, py, c.c_ulong(0))
    x.XSync(display, 0)


def button(down):
    xt.XTestFakeButtonEvent(display, 1, down, c.c_ulong(0))
    x.XSync(display, 0)


def until(condition):
    for _ in range(150):
        if condition():
            return
        time.sleep(0.01)
    raise RuntimeError(f"drag assertion failed at {condition.__code__.co_firstlineno}")


old, new = (220, 120), (410, 210)
fullscreen = os.getenv("BURAQ_FULLSCREEN") == "1"
reduced = os.getenv("BURAQ_REDUCED_MOTION") == "1"
if fullscreen:
    old, new = (132, 70), (860, 610)
background = pixel(*old)
process = subprocess.Popen([sys.argv[1]])
try:
    motion(*old)
    until(lambda: pointer() != 0 and pixel(*old) != background)
    window = pointer()
    color = pixel(*old)
    if fullscreen:
        # The right edge grows from x=144 to x=192. Probe a blank part
        # of the handle away from the text, before and after the animation.
        motion(185, 70)
        if reduced:
            if pointer() != window or pixel(185, 70) != color:
                raise RuntimeError("reduced motion must start at full width")
        else:
            if pointer() != 0 or pixel(185, 70) != background:
                raise RuntimeError("missing entrance animation")
            until(lambda: pointer() == window and pixel(185, 70) == color)
        info = subprocess.check_output(["xwininfo", "-id", str(window)], text=True)
        if "Width: 1024" not in info or "Height: 768" not in info:
            raise RuntimeError(info)
        motion(*old)
    button(True)
    motion(*new)
    until(lambda: pixel(*new) == color and pixel(*old) == background)
    button(False)
    motion(*old)
    until(lambda: pointer() == 0)
    motion(*new)
    until(lambda: pointer() == window)
    button(True)
    button(False)
    if process.wait(timeout=3) != 0:
        raise RuntimeError("tap to dismiss failed")
    print(f"transparent drag and native region relocation passed ({fullscreen=}, {reduced=})")
finally:
    if process.poll() is None:
        process.kill()
        process.wait()
    x.XCloseDisplay(display)
