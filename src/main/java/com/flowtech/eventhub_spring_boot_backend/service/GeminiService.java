
package com.flowtech.eventhub_spring_boot_backend.service;

import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;

@Service
public class GeminiService {

    private final Client client;

    public GeminiService(Client client) {
        this.client = client;
    }

    public String generateAnswer(String question) {

        String prompt = """
                You are EventHub AI Assistant.

                Help customers with:
                1. Event information
                2. Event recommendations
                3. Ticket booking guidance

                Rules:
                - Give simple and friendly answers.
                - Keep answers short, around 100 words.
                - Avoid unnecessary explanations.
                - If you don't know something, say so.
                
                Customer Question:
                """ + question;

        GenerateContentConfig config =
                GenerateContentConfig.builder()
                        .maxOutputTokens(200)
                        .temperature(0.5f)
                        .build();

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3.8-flash",
                        prompt,
                        config
                );

        return response.text();
    }
}
