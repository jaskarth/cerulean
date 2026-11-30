#version 150

#moj_import <fog.glsl>

uniform sampler2D Sampler0;

uniform vec4 ColorModulator;
uniform float FogStart;
uniform float FogEnd;
uniform vec4 FogColor;

in float vertexDistance;
in vec4 vertexColor;
in vec2 texCoord0;

out vec4 fragColor;

void main() {
    vec4 t = texture(Sampler0, texCoord0);

    // vec4 color = vec4(pow(t.r, 1.5 - p.r), pow(t.g, 1.5 - p.g), pow(t.b, 1.5 - p.b), t.a);
    float gray = (0.21 * t.r) + (0.71 * t.g) + (0.07 * t.b);
    float inv = 1 - gray;
    vec4 color = vec4(inv, inv, inv, clamp((inv * 1.4) - 0.4, 0, 1));


    fragColor = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor) * ColorModulator;
}
