#version 150

uniform sampler2D DiffuseSampler;

uniform vec4 ColorModulate;

in vec2 texCoord;

out vec4 fragColor;

float LinearizeDepth(float depth) {
    float z = depth * 2.0 - 1.0; // Back to NDC
    float near_plane = 1000.0;
    float far_plane = 21000.0;
    return (2.0 * near_plane * far_plane) / (far_plane + near_plane - z * (far_plane - near_plane));
}

void main() {
    vec4 color = texture(DiffuseSampler, texCoord);

    float linDepth = LinearizeDepth(color.x) / 21000.0;

    // blit final output of compositor into displayed back buffer
    fragColor = vec4(linDepth, linDepth, linDepth, 1.0) * ColorModulate;
}