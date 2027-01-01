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
