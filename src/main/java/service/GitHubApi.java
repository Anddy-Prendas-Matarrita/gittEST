
package service;

import domain.User;
import domain.Repo;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class GitHubApi {

    private static final String BASE_URL = "https://api.github.com";
    private final HttpClient client;
    private final ObjectMapper objectMapper;

    public GitHubApi() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.client = HttpClient.newHttpClient();
    }

    private HttpRequest.Builder buildBaseRequest(String url) {
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create(url))
                .header("Accept", "application/vnd.github+json")
                .header("User-Agent", "java-github-client");

        String token = System.getenv("GITHUB_TOKEN");
        if (token != null && !token.isBlank()) {
            builder.header("Authorization", "Bearer " + token);
        }
        return builder;
    }

    public Optional<User> fetchUser(String username) throws IOException, InterruptedException, ApiException {
        String url = BASE_URL + "/users/" + username;
        HttpRequest request = buildBaseRequest(url).GET().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 404) {
            return Optional.empty(); 
        } else if (response.statusCode() == 403) {
            String reset = response.headers().firstValue("X-RateLimit-Reset").orElse("N/A");
            throw new ApiException("Límite de peticiones excedido.", 403, reset);
        } else if (response.statusCode() != 200) {
            throw new ApiException("Error al consultar perfil. Código: " + response.statusCode(), response.statusCode(), null);
        }

        User user = objectMapper.readValue(response.body(), User.class);
        return Optional.of(user);
    }

    public List<Repo> fetchRepos(String username) throws IOException, InterruptedException, ApiException {
        String url = BASE_URL + "/users/" + username + "/repos?per_page=100&sort=updated"; 

        HttpRequest request = buildBaseRequest(url).GET().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 403) {
            String reset = response.headers().firstValue("X-RateLimit-Reset").orElse("N/A");
            throw new ApiException("Límite de peticiones excedido al cargar repositorios.", 403, reset);
        } else if (response.statusCode() != 200) {
             throw new ApiException("Error al consultar repositorios. Código: " + response.statusCode(), response.statusCode(), null);
        }

        Repo[] reposArray = objectMapper.readValue(response.body(), Repo[].class);
        return Arrays.asList(reposArray);
    }
}