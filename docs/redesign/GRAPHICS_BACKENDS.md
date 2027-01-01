# Backend checks

| Operation | Adapter | Evidence |
|---|---|---|
| Alpha clear and fill | Cairo image | PNG alpha assertions |
| UTF-8 drawing | PangoCairo | opaque pixels in text sample, shaping unverified |
| Window presentation | Cairo Xlib | Xvfb call sequence |
| Input region | X Shape | XTest routing verified on Xvfb |

See [native dependencies](../architecture/NATIVE_GRAPHICS.md).
