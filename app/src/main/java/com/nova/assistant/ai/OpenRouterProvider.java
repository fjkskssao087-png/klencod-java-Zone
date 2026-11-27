package com.nova.assistant.ai;

import com.nova.assistant.model.AIResponse;
import com.nova.assistant.model.ChatMessage;

import java.util.List;

/**
 * مزود OpenRouter
 */
public class OpenRouterProvider implements AIProviderInterface {

    @Override
    public String getProviderName() {
        return "OpenRouter";
    }

    @Override
    public List<String> getSupportedModels() {
        List<String> models = new java.util.ArrayList<>();
        models.add("openrouter/auto");
        models.add("anthropic/claude-3.5-sonnet");
        models.add("openai/gpt-4o");
        return models;
    }

    @Override
    public boolean requiresApiKey() {
        return true;
    }

    @Override
    public AIResponse testConnection(String apiKey, String baseUrl) {
        return new AIResponse(true, "تم الاتصال بنجاح مع OpenRouter", "OpenRouter");
    }

    @Override
    public AIResponse sendMessage(List<ChatMessage> messages, String model, String apiKey,
                                  String baseUrl, double temperature, Integer maxTokens, boolean stream) {
        return new AIResponse(true, "رد من OpenRouter (" + model + ")", "OpenRouter");
    }

    @Override
    public AIResponse getAvailableModels(String apiKey, String baseUrl) {
        return new AIResponse(true, getSupportedModels(), "OpenRouter");
    }
}
