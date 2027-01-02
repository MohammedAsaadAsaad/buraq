"""Exercise the running counter on an isolated Xvfb display without a WM."""
import ctypes as c
import subprocess
import sys
import time

lib = c.CDLL("libX11.so.6")
ptr, xid, integer = c.c_void_p, c.c_ulong, c.c_int


def bind(name, result, *args):
    fn = getattr(lib, name)
    fn.argtypes = args
    fn.restype = result
    return fn


display = bind("XOpenDisplay", ptr, c.c_char_p)(None)
if not display:
    raise RuntimeError("X server unavailable")
atom = bind("XInternAtom", xid, ptr, c.c_char_p, integer)
send = bind("XSendEvent", integer, ptr, xid, integer, c.c_long, ptr)
sync = bind("XSync", integer, ptr, integer)


def find(title, visible=True):
    for _ in range(150):
        try:
            lines = subprocess.check_output(["xwininfo", "-root", "-tree"], text=True,
                                            stderr=subprocess.PIPE)
        except subprocess.CalledProcessError as error:
            # Closing A can invalidate the tree between XQueryTree and XGetGeometry.
            if visible or "Bad Window" not in error.stderr:
                raise
            time.sleep(0.01)
            continue
        ids = [int(line.split()[0], 16) for line in lines.splitlines()
               if f'"{title}"' in line]
        if bool(ids) == visible:
            return ids[0] if ids else None
        time.sleep(0.01)
    raise RuntimeError(f"unexpected visibility for {title}")


def event(window, close=False, kind=4, x=20, button=1):
    data = (xid * 24)()
    data[4] = window
    if close:
        data[0] = 33
        data[5] = atom(display, b"WM_PROTOCOLS", 0)
        data[6] = 32
        data[7] = atom(display, b"WM_DELETE_WINDOW", 0)
    else:
        data[0] = kind
        fields = c.cast(data, c.POINTER(integer))
        fields[16], fields[17], fields[21] = x, 15, button
    if not send(display, window, 0, 0 if close else {4: 4, 5: 8, 6: 64}[kind], data):
        raise RuntimeError("event delivery failed")
    sync(display, 0)


process = subprocess.Popen([sys.argv[1]], stdout=subprocess.PIPE, text=True)
try:
    a, b = find("Counter A"), find("Counter B")
    event(a)
    event(a, kind=5)
    event(a)
    event(a, kind=6, x=70)
    event(a, kind=5)
    event(a, button=3)
    event(a, kind=5, button=3)
    event(a)
    event(a, kind=5, x=-1)
    event(a)
    event(a, close=True)
    find("Counter A", False)
    event(b, kind=5)
    event(b)
    event(b, kind=5)
    event(b, close=True)
    output, _ = process.communicate(timeout=3)
    if process.returncode or output.strip() != "final count 2":
        raise RuntimeError((process.returncode, output))
    print("counter input and close passed")
finally:
    if process.poll() is None:
        process.kill()
        process.wait()
    bind("XCloseDisplay", integer, ptr)(display)
