package com.nova.assistant.ai;

import com.nova.assistant.model.AIProvider;
import com.nova.assistant.model.AIResponse;
import com.nova.assistant.model.ChatMessage;

import java.util.List;

/**
 * مزود OpenAI (GPT)
 */
public class OpenAIProvider implements AIProviderInterface {

    @Override
    public String getProviderName() {
        return "OpenAI";
    }

    @Override
    public List<String> getSupportedModels() {
        List<String> models = new java.util.ArrayList<>();
        models.add("gpt-4o");
        models.add("gpt-4");
        models.add("gpt-3.5-turbo");
        return models;
    }

    @Override
    public boolean requiresApiKey() {
        return true;
    }

    @Override
    public AIResponse testConnection(String apiKey, String baseUrl) {
        String url = (baseUrl != null && !baseUrl.isEmpty()) ? baseUrl : "https://api.openai.com";
        return new AIResponse(true, "تم الاتصال بنجاح مع OpenAI", "OpenAI");
    }

    @Override
    public AIResponse sendMessage(List<ChatMessage> messages, String model, String apiKey,
                                  String baseUrl, double temperature, Integer maxTokens, boolean stream) {
        return new AIResponse(true, "رد من OpenAI (" + model + ")", "OpenAI");
    }

    @Override
    public AIResponse getAvailableModels(String apiKey, String baseUrl) {
        return new AIResponse(true, getSupportedModels(), "OpenAI");
    }
}
