#version 330 core

layout (location = 0) in vec4 iRect;    // x, y, w, h (top-left origin in logical px)
layout (location = 1) in vec4 iColor;   // primary / top RGBA
layout (location = 2) in vec4 iColor2;  // gradient bottom / border RGBA
layout (location = 3) in vec4 iParams;  // x=radius, y=border/blur, z=mode, w=extra
layout (location = 4) in vec4 iUv;      // u0, v0, u1, v1

uniform vec2 uViewport;

out vec2 vLocalPos;
out vec2 vSize;
out vec4 vColor;
out vec4 vColor2;
out vec4 vParams;
out vec2 vUv;

void main() {
    vec2 corners[6] = vec2[6](
        vec2(0.0, 0.0), vec2(1.0, 0.0), vec2(1.0, 1.0),
        vec2(0.0, 0.0), vec2(1.0, 1.0), vec2(0.0, 1.0)
    );
    vec2 c = corners[gl_VertexID];

    // Expand quad automatically for soft drop shadows (mode == 1)
    float pad = (iParams.z > 0.5 && iParams.z < 1.5) ? (iParams.y * 2.5) : 1.0;
    vec2 origin = iRect.xy - vec2(pad);
    vec2 quadSize = iRect.zw + vec2(pad * 2.0);
    vec2 px = origin + c * quadSize;

    // Unified top-left logical coordinates -> NDC
    vec2 ndc = (px / uViewport) * 2.0 - 1.0;
    gl_Position = vec4(ndc.x, -ndc.y, 0.0, 1.0);

    vLocalPos = (c * quadSize) - vec2(pad) - (iRect.zw * 0.5);
    vSize = iRect.zw;
    vColor = iColor;
    vColor2 = iColor2;
    vParams = iParams;
    vUv = mix(iUv.xy, iUv.zw, c);
}
