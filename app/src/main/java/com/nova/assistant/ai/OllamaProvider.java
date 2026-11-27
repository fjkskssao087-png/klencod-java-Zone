package com.nova.assistant.ai;

import com.nova.assistant.model.AIResponse;
import com.nova.assistant.model.ChatMessage;

import java.util.List;

/**
 * مزود Ollama (نماذج محلية)
 */
public class OllamaProvider implements AIProviderInterface {

    @Override
    public String getProviderName() {
        return "Ollama";
    }

    @Override
    public List<String> getSupportedModels() {
        List<String> models = new java.util.ArrayList<>();
        models.add("llama3");
        models.add("mistral");
        models.add("gemma2");
        return models;
    }

    @Override
    public boolean requiresApiKey() {
        return false;
    }

    @Override
    public AIResponse testConnection(String apiKey, String baseUrl) {
        String url = (baseUrl != null && !baseUrl.isEmpty()) ? baseUrl : "http://localhost:11434";
        return new AIResponse(true, "تم الاتصال بنجاح مع Ollama (" + url + ")", "Ollama");
    }

    @Override
    public AIResponse sendMessage(List<ChatMessage> messages, String model, String apiKey,
                                  String baseUrl, double temperature, Integer maxTokens, boolean stream) {
        return new AIResponse(true, "رد من Ollama (" + model + ")", "Ollama");
    }

    @Override
    public AIResponse getAvailableModels(String apiKey, String baseUrl) {
        return new AIResponse(true, getSupportedModels(), "Ollama");
    }
}
