#version 300 es
precision highp float;

layout (location = 0) in vec4 iRect;
layout (location = 1) in vec4 iColor;
layout (location = 2) in vec4 iColor2;
layout (location = 3) in vec4 iParams;
layout (location = 4) in vec4 iUv;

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

    float pad = (iParams.z > 0.5 && iParams.z < 1.5) ? (iParams.y * 2.5) : 1.0;
    vec2 origin = iRect.xy - vec2(pad);
    vec2 quadSize = iRect.zw + vec2(pad * 2.0);
    vec2 px = origin + c * quadSize;

    vec2 ndc = (px / uViewport) * 2.0 - 1.0;
    gl_Position = vec4(ndc.x, -ndc.y, 0.0, 1.0);

    vLocalPos = (c * quadSize) - vec2(pad) - (iRect.zw * 0.5);
    vSize = iRect.zw;
    vColor = iColor;
    vColor2 = iColor2;
    vParams = iParams;
    vUv = mix(iUv.xy, iUv.zw, c);
}
