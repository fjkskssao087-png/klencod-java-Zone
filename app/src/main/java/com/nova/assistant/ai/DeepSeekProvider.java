package com.nova.assistant.ai;

import com.nova.assistant.model.AIResponse;
import com.nova.assistant.model.ChatMessage;

import java.util.List;

/**
 * مزود DeepSeek
 */
public class DeepSeekProvider implements AIProviderInterface {

    @Override
    public String getProviderName() {
        return "DeepSeek";
    }

    @Override
    public List<String> getSupportedModels() {
        List<String> models = new java.util.ArrayList<>();
        models.add("deepseek-chat");
        models.add("deepseek-coder");
        return models;
    }

    @Override
    public boolean requiresApiKey() {
        return true;
    }

    @Override
    public AIResponse testConnection(String apiKey, String baseUrl) {
        return new AIResponse(true, "تم الاتصال بنجاح مع DeepSeek", "DeepSeek");
    }

    @Override
    public AIResponse sendMessage(List<ChatMessage> messages, String model, String apiKey,
                                  String baseUrl, double temperature, Integer maxTokens, boolean stream) {
        return new AIResponse(true, "رد من DeepSeek (" + model + ")", "DeepSeek");
    }

    @Override
    public AIResponse getAvailableModels(String apiKey, String baseUrl) {
        return new AIResponse(true, getSupportedModels(), "DeepSeek");
    }
}
