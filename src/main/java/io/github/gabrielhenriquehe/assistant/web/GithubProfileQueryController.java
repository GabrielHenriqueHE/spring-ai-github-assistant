package io.github.gabrielhenriquehe.assistant.web;

import io.github.gabrielhenriquehe.assistant.ai.agent.GithubProfileQueryAssistant;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/assistant")
public class GithubProfileQueryController {

    private final GithubProfileQueryAssistant ghQueryAssistant;

    public GithubProfileQueryController(GithubProfileQueryAssistant ghQueryAssistant) {
        this.ghQueryAssistant = ghQueryAssistant;
    }

    @PostMapping
    public Mono<String> execute(@RequestBody QueryAssistantRequest request) {
        return this.ghQueryAssistant.execute(request.message());
    }

    public record QueryAssistantRequest(String message) {
    }
}
