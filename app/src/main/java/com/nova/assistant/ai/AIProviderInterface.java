package com.nova.assistant.ai;

import com.nova.assistant.model.AIProvider;
import com.nova.assistant.model.AIResponse;
import com.nova.assistant.model.ChatMessage;

import java.util.List;

/**
 * واجهة عامة لجميع مزودي الذكاء الاصطناعي
 */
public interface AIProviderInterface {
    String getProviderName();
    List<String> getSupportedModels();
    boolean requiresApiKey();

    AIResponse testConnection(String apiKey, String baseUrl);

    AIResponse sendMessage(
            List<ChatMessage> messages,
            String model,
            String apiKey,
            String baseUrl,
            double temperature,
            Integer maxTokens,
            boolean stream);

    AIResponse getAvailableModels(String apiKey, String baseUrl);
}
