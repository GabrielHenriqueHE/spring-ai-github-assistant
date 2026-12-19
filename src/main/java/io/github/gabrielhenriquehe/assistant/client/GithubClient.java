package io.github.gabrielhenriquehe.assistant.client;

import io.github.gabrielhenriquehe.assistant.client.objects.UserProfileRepositoriesRepresentation;
import io.github.gabrielhenriquehe.assistant.client.objects.UserProfileRepresentation;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class GithubClient {

    private final WebClient client;

    public GithubClient(WebClient.Builder builder) {
        this.client = builder
            .baseUrl("https://api.github.com")
            .build();
    }

    public Mono<UserProfileRepresentation> profile(String username) {
        return this.client.get()
            .uri("/users/{username}", username)
            .retrieve()
            .bodyToMono(UserProfileRepresentation.class);
    }

    public Mono<UserProfileRepositoriesRepresentation> repositories(String username) {
        return this.client.get()
            .uri("/users/{username}/repos", username)
            .retrieve()
            .bodyToFlux(UserProfileRepositoriesRepresentation.UserProfileRepositoryRepresentation.class)
            .collectList()
            .map(UserProfileRepositoriesRepresentation::new);
    }
}
