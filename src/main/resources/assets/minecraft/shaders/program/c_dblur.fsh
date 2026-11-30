#version 150

uniform sampler2D DiffuseSampler;
uniform sampler2D Cerulean_DepthSampler;
uniform sampler2D Cerulean_MainSampler;

in vec2 texCoord;
in vec2 sampleStep;

uniform float Radius;

uniform float Cerulean_FarPlane;

out vec4 fragColor;

float LinearizeDepth(float depth) {
    float near = 0.05;
    float far = Cerulean_FarPlane;

    float z = depth * 2.0 - 1.0; // back to NDC
    return (2.0 * near * far) / (far + near - z * (far - near));
}

void main() {
    vec4 outColor = texture(DiffuseSampler, texCoord);

    vec4 depthColor = texture(Cerulean_DepthSampler, texCoord);
    // linearize!
    // 8 is chosen as an abritrary value
    depthColor.r = LinearizeDepth(depthColor.r) / (8 * 4);

    vec4 actual = texture(Cerulean_MainSampler, texCoord);

    fragColor = mix(actual, outColor, sqrt(min(depthColor.r, 1.0)));
}
