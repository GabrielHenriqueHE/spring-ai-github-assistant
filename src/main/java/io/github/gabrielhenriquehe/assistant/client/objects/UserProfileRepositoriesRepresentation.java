package io.github.gabrielhenriquehe.assistant.client.objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.net.URI;
import java.util.Collection;

public record UserProfileRepositoriesRepresentation(
    Collection<UserProfileRepositoryRepresentation> repositories
) {
    public record UserProfileRepositoryRepresentation(
        Integer id,
        String name,
        @JsonProperty("html_url") URI url
    ) {
    }
}
