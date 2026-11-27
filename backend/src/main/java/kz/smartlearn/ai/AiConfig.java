package kz.smartlearn.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;

@Configuration
public class AiConfig {
    @Bean
    AiProvider aiProvider(@Value("${app.gemini-key}") String key,
                          @Value("${app.gemini-model}") String model) {
        return key.isBlank() ? new MockAiProvider() : new GeminiAiProvider(key, model);
    }
}
