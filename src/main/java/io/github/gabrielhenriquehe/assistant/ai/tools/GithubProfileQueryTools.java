package io.github.gabrielhenriquehe.assistant.ai.tools;

import io.github.gabrielhenriquehe.assistant.client.GithubClient;
import io.github.gabrielhenriquehe.assistant.client.objects.UserProfileRepositoriesRepresentation;
import io.github.gabrielhenriquehe.assistant.client.objects.UserProfileRepresentation;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class GithubProfileQueryTools {

    private final GithubClient client;

    public GithubProfileQueryTools(GithubClient client) {
        this.client = client;
    }

    @Tool(
        name = "gh_profile",
        description = """
            Use when someone asks for summarized or specific information about user's Github profile. It returns username, URL, real name and total public repositories.
            """
    )
    public UserProfileRepresentation profile(
        @ToolParam(
            required = true,
            description = "Username needed to realize Github's API query."
        ) String username
    ) {
        return this.client.profile(username).block();
    }

    @Tool(
        name = "gh_repositories",
        description = """
            Use when someone asks for details about specific profile repository list, which returns ID, name and URL.
            """
    )
    public UserProfileRepositoriesRepresentation repositories(
        @ToolParam(
            required = true,
            description = "Username needed to realize Github's API query."
        ) String username
    ) {
        return this.client.repositories(username).block();
    }
}
