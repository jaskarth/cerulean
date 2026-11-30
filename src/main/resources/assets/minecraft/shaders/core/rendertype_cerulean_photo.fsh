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

float gammaElementToLinear(float srgb, float gamma) {
    if (srgb<0) return 0.0;

    if (srgb <= 0.04045) {
        return srgb / 12.92;
    } else if (srgb <= 1.0) {
        return pow((srgb + 0.055) / 1.055, gamma);
    } else {
        return 1.0;
    }
}

float linearElementToGamma(float linearElement, float gamma) {
    if (linearElement<0) {
        return 0.0;
    } else if (linearElement <= 0.0031308) {
        return linearElement * 12.92;
    } else if (linearElement <= 1.0) {
        return 1.055 * pow(linearElement, 1.0 / gamma) - 0.055;
    } else {
        return 1.0;
    }
}

float tchannel(float t, float p) {
    float v = 0.75;
    //return (t * p * v) + (pow(t, 2.0 - p) * (1 - v));

    t = gammaElementToLinear(t, 2.4);
    // p = gammaElementToLinear(p, 2.4);
    // t *= p;

    t = (t * p * v) + (pow(t, 2.0 - p) * (1 - v));

    return linearElementToGamma(t, 2.4);

    // return t + p - t * p;
    // return 1.0 - sqrt((1.0 - t) * (1.0 - p));
}

void main() {
    vec4 t = texture(Sampler0, texCoord0);
    vec4 p = vertexColor;

    // vec4 color = vec4(pow(t.r, 1.5 - p.r), pow(t.g, 1.5 - p.g), pow(t.b, 1.5 - p.b), t.a);
    vec4 color = vec4(tchannel(t.r, p.r), tchannel(t.g, p.g), tchannel(t.b, p.b), t.a);

    if (color.a < 0.1) {
        discard;
    }
    fragColor = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor) * ColorModulator;
}
