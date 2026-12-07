
package com.flowtech.eventhub_spring_boot_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.genai.Client;

@Configuration
public class AIConfig {

    @Bean
    public Client geminiClient() {

        String apiKey = System.getenv("GOOGLE_API_KEY");

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                "Gemini API key not found!"
            );
        }

        return Client.builder()
                .apiKey(apiKey)
                .build();
    }
}
