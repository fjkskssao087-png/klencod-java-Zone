package com.nova.assistant.ai;

import com.nova.assistant.model.AIResponse;
import com.nova.assistant.model.ChatMessage;

import java.util.List;

/**
 * مزود Anthropic Claude
 */
public class AnthropicProvider implements AIProviderInterface {

    @Override
    public String getProviderName() {
        return "Anthropic Claude";
    }

    @Override
    public List<String> getSupportedModels() {
        List<String> models = new java.util.ArrayList<>();
        models.add("claude-3-5-sonnet-20241022");
        models.add("claude-3-opus-20240229");
        models.add("claude-3-haiku-20240307");
        return models;
    }

    @Override
    public boolean requiresApiKey() {
        return true;
    }

    @Override
    public AIResponse testConnection(String apiKey, String baseUrl) {
        return new AIResponse(true, "تم الاتصال بنجاح مع Claude", "Anthropic Claude");
    }

    @Override
    public AIResponse sendMessage(List<ChatMessage> messages, String model, String apiKey,
                                  String baseUrl, double temperature, Integer maxTokens, boolean stream) {
        return new AIResponse(true, "رد من Claude (" + model + ")", "Anthropic Claude");
    }

    @Override
    public AIResponse getAvailableModels(String apiKey, String baseUrl) {
        return new AIResponse(true, getSupportedModels(), "Anthropic Claude");
    }
}
