#version 150

uniform sampler2D DiffuseSampler;
uniform sampler2D Cerulean_DepthSampler;

uniform float Cerulean_FarPlane;

in vec2 texCoord;

out vec4 fragColor;

float LinearizeDepth(float depth) {
    float near = 0.05;
    float far = Cerulean_FarPlane;

    float z = depth * 2.0 - 1.0; // back to NDC
    return (2.0 * near * far) / (far + near - z * (far - near));
}


void main() {
    vec4 depthColor = texture(Cerulean_DepthSampler, texCoord);
    // linearize!
    depthColor.r = LinearizeDepth(depthColor.r) / (Cerulean_FarPlane);

    float diff = mix(0.002, 0.01, depthColor.r);
    float x1 = clamp(texCoord.x - diff, 0, 1);
    float x2 = clamp(texCoord.x + diff, 0, 1);

    vec4 leftColor = texture(DiffuseSampler, vec2(x1, texCoord.y));
    vec4 rightColor = texture(DiffuseSampler, vec2(x2, texCoord.y));
    vec4 diffuseColor = texture(DiffuseSampler, texCoord);

    fragColor = vec4(leftColor.r, rightColor.g, rightColor.b, 1.0);

}
