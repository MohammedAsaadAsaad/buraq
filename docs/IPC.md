# IPC

`IpcChannel` in `buraq_runtime` provides typed in-process message delivery with protocol version validation (`IpcStatus.invalid_version`), byte-length limits (`IpcStatus.oversized`), bounded buffering (`IpcStatus.full`), and clean shutdown (`IpcStatus.closed`).
