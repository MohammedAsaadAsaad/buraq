#!/usr/bin/env python3
"""buraq_asset_pack.py — Pack any PNG/JPG/WebP image into compact Buraq .bimg (BQIM RLE-RGBA)."""
import sys, struct
from PIL import Image

def encode_bimg(img: Image.Image) -> bytes:
    rgba = img.convert("RGBA")
    w, h = rgba.size
    px = list(rgba.getdata())
    out = bytearray(struct.pack("<4sHHB3x", b"BQIM", w, h, 1))
    i = 0
    n = len(px)
    while i < n:
        # Check run length
        run = 1
        while i + run < n and run < 128 and px[i + run] == px[i]:
            run += 1
        if run >= 3:
            out.append(127 + run)
            out.extend(px[i])
            i += run
        else:
            lit_start = i
            lit_len = 0
            while i < n and lit_len < 128:
                # Stop literal chunk if a run of >= 3 starts here
                if i + 2 < n and px[i] == px[i + 1] == px[i + 2]:
                    break
                i += 1
                lit_len += 1
            out.append(lit_len - 1)
            for j in range(lit_start, lit_start + lit_len):
                out.extend(px[j])
    return bytes(out)

def main():
    if len(sys.argv) < 3:
        print("Usage: buraq_asset_pack.py <input.(png|jpg|webp)> <output.bimg> [max_w] [max_h]")
        sys.exit(1)
    inp, outp = sys.argv[1], sys.argv[2]
    img = Image.open(inp).convert("RGBA")
    if len(sys.argv) >= 5:
        img = img.resize((int(sys.argv[3]), int(sys.argv[4])), Image.Resampling.LANCZOS)
    data = encode_bimg(img)
    with open(outp, "wb") as f:
        f.write(data)
    raw_sz = img.size[0] * img.size[1] * 4
    print(f"Packed {inp} ({img.size[0]}x{img.size[1]}) -> {outp}: {len(data):,} bytes ({100.0*len(data)/raw_sz:.1f}% of raw RGBA)")

if __name__ == "__main__":
    main()
