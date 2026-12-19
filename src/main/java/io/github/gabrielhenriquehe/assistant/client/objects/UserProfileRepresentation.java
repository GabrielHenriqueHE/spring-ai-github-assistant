package io.github.gabrielhenriquehe.assistant.client.objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.net.URI;

public record UserProfileRepresentation(
    String login,
    @JsonProperty("html_url") URI url,
    String name,
    String bio,
    @JsonProperty("public_repos") Integer repositories
) {
}
