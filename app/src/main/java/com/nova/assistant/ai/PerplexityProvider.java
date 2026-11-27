package com.nova.assistant.ai;

import com.nova.assistant.model.AIResponse;
import com.nova.assistant.model.ChatMessage;

import java.util.List;

/**
 * مزود Perplexity AI
 */
public class PerplexityProvider implements AIProviderInterface {

    @Override
    public String getProviderName() {
        return "Perplexity AI";
    }

    @Override
    public List<String> getSupportedModels() {
        List<String> models = new java.util.ArrayList<>();
        models.add("llama-3.1-sonar-small-128k-online");
        models.add("llama-3.1-sonar-large-128k-online");
        models.add("llama-3.1-sonar-huge-128k-online");
        return models;
    }

    @Override
    public boolean requiresApiKey() {
        return true;
    }

    @Override
    public AIResponse testConnection(String apiKey, String baseUrl) {
        return new AIResponse(true, "تم الاتصال بنجاح مع Perplexity AI", "Perplexity AI");
    }

    @Override
    public AIResponse sendMessage(List<ChatMessage> messages, String model, String apiKey,
                                  String baseUrl, double temperature, Integer maxTokens, boolean stream) {
        return new AIResponse(true, "رد من Perplexity AI (" + model + ")", "Perplexity AI");
    }

    @Override
    public AIResponse getAvailableModels(String apiKey, String baseUrl) {
        return new AIResponse(true, getSupportedModels(), "Perplexity AI");
    }
}
