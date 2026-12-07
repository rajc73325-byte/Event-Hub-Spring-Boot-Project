
package com.flowtech.eventhub_spring_boot_backend.service;

import org.springframework.stereotype.Service;

@Service
public class AIService {

    private final GeminiService geminiService;

    public AIService(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    public String askQuestion(String question) {

        if (question == null || question.isBlank()) {
            throw new IllegalArgumentException(
                "Question cannot be empty"
            );
        }

        return geminiService.generateAnswer(question);
    }
}
