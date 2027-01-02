# Linux x86-64 release sizes in bytes

Measured with quds build --release --no-cache and stat. Sizes include application logic and exclude shared libraries.

| Application | Bytes |
|---|---:|
| service_only | 26944 |
| headless_worker | 18712 |
| custom_rendering | 18848 |
| multi_window | 47648 |
| hybrid_application | 51736 |

The historical tracked Linux CLI was 59600 bytes, Windows CLI 163328 and Android APK 569969. These are different workloads and cannot establish a reduction.

After X11 event support the counter measured 47712 bytes, multi-window 47664 and hybrid 55912. Hybrid now includes poll, eventfd, X event routing and resize handling. The service, worker and PNG sample sizes were unchanged.

Reactive labels — counter 51808, multi-window 51760, hybrid 60008 bytes. Service, worker and PNG sizes unchanged. The optional source path is compiled into the common View update method, including for static multi-window (+4096 bytes). Investigate specializing static labels.

Generic bindings with Quds ee5b2fd, tests/composited.sh, Linux x86-64.
Counter 51808 and hybrid 60008 bytes remained unchanged. The static multi-window
sample measured 47664 bytes (4096 fewer). Service 26944, worker 18712 and
custom rendering 18848 bytes. These are executable sizes only.

Widget taps on Linux x86-64 measured counter 51808, multi-window 51760 and hybrid 64104 bytes. The latter two grew 4096 bytes each with hit testing reachable from next_event. Service and worker stayed at 26944 and 18712 bytes.

After drag support the counter measured 55904 bytes (+4096), multi-window 51760 and hybrid 64104. Headless sizes were unchanged. Gesture routing is currently included in every X11 event pump.

Quds 2ac774c with Placement and Fill, Linux release bytes from tests/composited.sh. Transparent window 55936, counter 55920, multi-window 51776, hybrid 64120, service 26944 and worker 18712. The X11 figures exclude installed shared libraries.

Animated transparent_window release binary on Linux x86-64 measured 55984 bytes (+48). Windowed and fullscreen use the same executable. Other measured binaries were unchanged from the placement checkpoint.
