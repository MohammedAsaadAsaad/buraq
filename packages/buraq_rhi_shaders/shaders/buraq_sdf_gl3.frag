#version 330 core

in vec2 vLocalPos;
in vec2 vSize;
in vec4 vColor;
in vec4 vColor2;
in vec4 vParams;
in vec2 vUv;

uniform sampler2D uAtlas;
uniform sampler2D uImage;

out vec4 FragColor;

float sdRoundedBox(vec2 p, vec2 b, float r) {
    vec2 q = abs(p) - b + vec2(r);
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

void main() {
    int mode = int(vParams.z + 0.5);
    vec2 halfSz = vSize * 0.5;
    float radius = min(vParams.x, min(halfSz.x, halfSz.y));

    if (mode == 6) {
        // Authentic Material 3 Rounded-Clipped Soft Ink Ripple + Hold Highlight
        float dist = sdRoundedBox(vLocalPos, halfSz, radius);
        float aa = max(fwidth(dist), 0.40);
        float clipMask = 1.0 - smoothstep(-aa, aa, dist);
        if (clipMask < 0.004) discard;
        float rDist = length(vLocalPos - vUv) - vParams.y;
        float softEdge = max(vParams.y * 0.14, 10.0);
        float waveMask = 1.0 - smoothstep(-softEdge, 4.0, rDist);
        float outA = clipMask * max(waveMask * vColor.a, vColor2.a);
        if (outA < 0.003) discard;
        FragColor = vec4(vColor.rgb * outA, outA);
        return;
    }

    if (mode == 5) {
        // GPU Embedded Image Asset with crisp SDF rounded-corner clipping!
        float dist = sdRoundedBox(vLocalPos, halfSz, radius);
        float aa = max(fwidth(dist), 0.35);
        float mask = 1.0 - smoothstep(-aa, aa, dist);
        if (mask < 0.004) discard;
        vec4 tex = texture(uImage, vUv);
        vec4 col = tex * vColor;
        float outA = col.a * mask;
        if (outA < 0.004) discard;
        FragColor = vec4(col.rgb * outA, outA);
        return;
    }

    if (mode == 3) {
        // Crisp 44px Pure OpenType Tajawal + 32 Geometric Vector Icons
        float rawA = texture(uAtlas, vUv).r;
        float gamma = (vParams.x > 0.2) ? vParams.x : 0.88;
        float alpha = pow(clamp(rawA, 0.0, 1.0), gamma);
        float outA = alpha * vColor.a;
        if (outA < 0.004) discard;
        FragColor = vec4(vColor.rgb * outA, outA);
        return;
    }

    if (mode == 4) {
        // True GPU SDF CircularProgressIndicator (track ring + smooth rounded-cap progress arc)
        float sw = max(vParams.y, 2.0);
        float outerR = min(halfSz.x, halfSz.y) - 0.5;
        float midR = max(outerR - sw * 0.5, 1.0);
        float rDist = abs(length(vLocalPos) - midR) - sw * 0.5;
        float aa = max(fwidth(rDist), 0.45);
        float ringMask = 1.0 - smoothstep(-aa, aa, rDist);
        if (ringMask < 0.004) discard;

        // Angle clockwise from top (-PI/2) + optional spin phase in vParams.w
        float startA = vParams.w;
        float ang = atan(vLocalPos.y, vLocalPos.x) - startA;
        ang = mod(ang + 6.2831853, 6.2831853);
        float sweep = clamp(vParams.x, 0.0, 1.0) * 6.2831853;

        float arcMask = 0.0;
        if (sweep >= 6.28) {
            arcMask = ringMask;
        } else if (sweep > 0.001) {
            float inArc = step(ang, sweep) * ringMask;
            // Smooth rounded endcaps at startA and startA + sweep
            vec2 p0 = vec2(cos(startA), sin(startA)) * midR;
            vec2 p1 = vec2(cos(startA + sweep), sin(startA + sweep)) * midR;
            float cap0 = 1.0 - smoothstep(-aa, aa, length(vLocalPos - p0) - sw * 0.5);
            float cap1 = 1.0 - smoothstep(-aa, aa, length(vLocalPos - p1) - sw * 0.5);
            arcMask = clamp(max(inArc, max(cap0, cap1)), 0.0, 1.0);
        }

        vec4 trackCol = vColor2 * (ringMask * vColor2.a);
        vec4 activeCol = vColor * (arcMask * vColor.a);
        // Premultiplied over: active arc over track ring
        vec4 outCol = activeCol + trackCol * (1.0 - activeCol.a);
        if (outCol.a < 0.004) discard;
        FragColor = outCol;
        return;
    }

    if (mode == 1) {
        // Refined tight cubic-falloff elevation shadow radiating from ACTUAL widget box
        float blur = max(vParams.y, 1.0);
        vec2 innerHalf = max(halfSz - vec2(blur * 1.5), vec2(1.0));
        float innerR = min(max(vParams.x - blur * 0.35, 0.0), min(innerHalf.x, innerHalf.y));
        float sDist = sdRoundedBox(vLocalPos, innerHalf, innerR);
        float shadow = 1.0 - smoothstep(-blur * 0.20, blur * 1.35, sDist);
        shadow = shadow * shadow * shadow;
        float outA = shadow * vColor.a;
        if (outA < 0.003) discard;
        FragColor = vec4(vColor.rgb * outA, outA);
        return;
    }

    float dist = sdRoundedBox(vLocalPos, halfSz, radius);
    float aa = max(fwidth(dist), 0.35);

    if (mode == 2) {
        // Crisp SDF ring / stroked rounded border
        float bw = max(vParams.y, 1.0);
        float outer = 1.0 - smoothstep(-aa, aa, dist);
        float inner = 1.0 - smoothstep(-aa, aa, dist + bw);
        float ring = clamp(outer - inner, 0.0, 1.0);
        float outA = ring * vColor.a;
        if (outA < 0.004) discard;
        FragColor = vec4(vColor.rgb * outA, outA);
        return;
    }

    // Mode 0: Crisp SDF Rounded Rect + Vertical Gradient + Optional Border
    float fillMask = 1.0 - smoothstep(-aa, aa, dist);
    if (fillMask < 0.004) discard;

    float gradT = clamp((vLocalPos.y + halfSz.y) / max(vSize.y, 1.0), 0.0, 1.0);
    vec4 col = mix(vColor, vColor2, gradT);

    if (vParams.y > 0.05) {
        float bw = vParams.y;
        float borderMix = smoothstep(-bw - aa, -bw + aa, dist);
        vec3 bCol = mix(col.rgb * 1.35 + vec3(0.08), vec3(1.0), 0.15);
        col.rgb = mix(col.rgb, bCol, borderMix * 0.55);
    }

    float outA = fillMask * col.a;
    FragColor = vec4(col.rgb * outA, outA);
}
