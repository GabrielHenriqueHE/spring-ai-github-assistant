package io.github.gabrielhenriquehe.assistant.ai.agent;

import io.github.gabrielhenriquehe.assistant.ai.tools.GithubProfileQueryTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class GithubProfileQueryAssistant {

    private final ChatClient chat;
    private final GithubProfileQueryTools tools;
    @Value("classpath:/ai/guardails/query-assitant.txt")
    private Resource guardrails;

    public GithubProfileQueryAssistant(ChatClient.Builder builder, GithubProfileQueryTools tools) {
        this.chat = builder.build();
        this.tools = tools;
    }

    public Mono<String> execute(String message) {
        try {
            return this.chat.prompt()
                .system(this.guardrails.getContentAsString(StandardCharsets.UTF_8))
                .user(message)
                .tools(this.tools)
                .stream()
                .content()
                .collectList()
                .map(chunk -> String.join("", chunk));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
