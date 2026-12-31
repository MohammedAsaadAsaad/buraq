#version 330 core

in vec2 vLocalPos;
in vec2 vSize;
in vec4 vColor;
in vec4 vColor2;
in vec4 vParams;
in vec2 vUv;

uniform sampler2D uAtlas;

out vec4 FragColor;

float sdRoundedBox(vec2 p, vec2 b, float r) {
    vec2 q = abs(p) - b + vec2(r);
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

void main() {
    int mode = int(vParams.z + 0.5);
    vec2 halfSz = vSize * 0.5;
    float radius = min(vParams.x, min(halfSz.x, halfSz.y));

    if (mode == 3) {
        // Multi-script anti-aliased GPU Glyph Atlas text (supersampled 46px Tajawal)
        float rawA = texture(uAtlas, vUv).r;
        float alpha = pow(clamp(rawA, 0.0, 1.0), 0.88);
        float outA = alpha * vColor.a;
        if (outA < 0.004) discard;
        FragColor = vec4(vColor.rgb * outA, outA);
        return;
    }

    float dist = sdRoundedBox(vLocalPos, halfSz, radius);
    float aa = max(fwidth(dist), 0.35);

    if (mode == 1) {
        // Soft Gaussian-like SDF drop shadow
        float blur = max(vParams.y, 1.0);
        float shadow = 1.0 - smoothstep(-blur * 0.35, blur * 1.65, dist);
        shadow = shadow * shadow;
        float outA = shadow * vColor.a;
        if (outA < 0.003) discard;
        FragColor = vec4(vColor.rgb * outA, outA);
        return;
    }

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

    // Mode 0: Crisp SDF Rounded Rect / Squircle + Vertical Gradient + Optional Border
    float fillMask = 1.0 - smoothstep(-aa, aa, dist);
    if (fillMask < 0.004) discard;

    float gradT = clamp((vLocalPos.y + halfSz.y) / max(vSize.y, 1.0), 0.0, 1.0);
    vec4 col = mix(vColor, vColor2, gradT);

    // Optional hairline border when vParams.y > 0.0
    if (vParams.y > 0.05) {
        float bw = vParams.y;
        float borderMix = smoothstep(-bw - aa, -bw + aa, dist);
        // Subtle crisp highlight/border derived from vParams.w or border brightness
        vec3 bCol = mix(col.rgb * 1.35 + vec3(0.08), vec3(1.0), 0.15);
        col.rgb = mix(col.rgb, bCol, borderMix * 0.55);
    }

    float outA = fillMask * col.a;
    FragColor = vec4(col.rgb * outA, outA);
}
