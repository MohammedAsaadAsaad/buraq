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

Clipped label painting with Quds 2ac774c, Linux release bytes.
Counter 60040 (+4120), multi_window 51800 (+24), hybrid 64144 (+24),
transparent_window 56008 (+24). Worker, service and custom drawing unchanged.
Compared the counter from e34c885 and this tree with identical --release
--no-cache flags. GNU size reported text 48441 to 48803, data 1937 to 1961,
BSS unchanged. readelf -Wl showed the executable LOAD segment growing from
0x8fb9 to 0x9079, moving the following segment from 0xb000 to 0xc000.
Page alignment accounts for the extra 4096 bytes on disk.

M6.01 Linux release. Service 26944, worker 18712, custom rendering 18848, counter 60040, multi-window 51800, hybrid 68240 and transparent 60104 bytes. Against b794852, size showed +576 and +544 text bytes for hybrid and transparent respectively, unchanged data and BSS. readelf -Wl confirmed the following LOAD offset shifted one 4096-byte page in both binaries.

M6.02 Linux release with Quds 2ac774c. Against e62e4ac, identical --release --no-cache builds.

| Example | Bytes | File delta | GNU size text delta |
|---|---:|---:|---:|
| Counter | 68248 | +8208 | +4818 |
| Hybrid | 76448 | +8208 | +4874 |
| Multi-window | 55912 | +4112 | +4930 |
| Transparent | 64216 | +4112 | +4810 |

Each added 152 data bytes with unchanged BSS. The common layout and flush
paths reference baseline measurement and every X11 window installs a provider,
so even fixed-only applications retain this code. readelf -Wl showed the
read-only LOAD offset increasing by 4096 in all four binaries. The writable
offset moved by 8064 for counter and hybrid versus 3968 for the other two.
Investigate opt-in specialization before release. Service 26944, worker
18712 and custom rendering 18848 remained unchanged.

M6.03.01 Linux release compared with ddad334. Multi-window 60008 bytes (+4096), size showed +664 text bytes and unchanged data and BSS. readelf -Wl showed the following LOAD offset moved from 0xb000 to 0xc000. Counter 68248, transparent 64216, hybrid 76448, worker 18712, service 26944 and custom rendering 18848 unchanged.

M6.03.02 Linux release. All seven measured executable sizes matched the 8610ac1 checkpoint. This compares file sizes only.

M6.03.03.01 Linux release versus af910cc. Counter 72344, multi-window 64104, hybrid 80544 and transparent 68312 bytes, each up 4096. GNU size text increased 3896, 4152, 3760 and 3736 bytes respectively with unchanged data and BSS. readelf showed a one-page shift in following LOAD segments. Alignment now invokes dry sizing from common layout, retaining intrinsic sizing in all four. Evaluate optional dispatch before adding more mandatory paths. Service 26944, worker 18712 and custom rendering 18848 unchanged.

M6.03.03.02 Linux release with Quds 2ac774c (tests/composited.sh). Service 26832, worker 18560, custom rendering 18640, counter 71888, multi-window 63696, hybrid 80080 and transparent 71888 bytes.

M6.03.03.03 Linux release with Quds 2ac774c (tests/composited.sh). Service 26832, worker 18560, custom rendering 18640, counter 75984, multi-window 67792, hybrid 84176 and transparent 75984 bytes (+4096 page alignment on UI examples; headless binaries unchanged).

M6.03.04 & M6.03.05 Linux release with Quds 2ac774c (tests/composited.sh). Service 26832, worker 18560, custom rendering 18640, counter 80080, multi-window 71888, hybrid 88272 and transparent 80080 bytes (+4096 page alignment on UI examples; headless binaries unchanged).

M6.03.06 Linux release with Quds 2ac774c (tests/composited.sh). Service 26832, worker 18560, custom rendering 18640, counter 88272, multi-window 80080, hybrid 96464 and transparent 88272 bytes (headless binaries unchanged).
