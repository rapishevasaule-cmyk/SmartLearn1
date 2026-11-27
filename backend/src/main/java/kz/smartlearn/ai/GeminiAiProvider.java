package kz.smartlearn.ai;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.*;
import org.springframework.web.client.RestClient;

public class GeminiAiProvider implements AiProvider {
    private final RestClient client;
    private final String model;

    public GeminiAiProvider(String apiKey, String model) {
        this.client = RestClient.builder()
                .baseUrl("https://generativelanguage.googleapis.com/v1beta")
                .defaultHeader("x-goog-api-key", apiKey)
                .build();
        this.model = model;
    }

    @Override
    public String generate(String prompt) {
        var body = Map.of("contents", List.of(Map.of("parts", List.of(Map.of("text", prompt)))));
        JsonNode json = client.post()
                .uri("/models/{model}:generateContent", model)
                .body(body)
                .retrieve()
                .body(JsonNode.class);
        return json.path("candidates").path(0).path("content").path("parts").path(0)
                .path("text").asText("Жауап алынбады");
    }
}
