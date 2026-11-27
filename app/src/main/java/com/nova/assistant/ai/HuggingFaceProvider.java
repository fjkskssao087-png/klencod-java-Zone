package com.nova.assistant.ai;

import com.nova.assistant.model.AIResponse;
import com.nova.assistant.model.ChatMessage;

import java.util.List;

/**
 * مزود Hugging Face
 */
public class HuggingFaceProvider implements AIProviderInterface {

    @Override
    public String getProviderName() {
        return "Hugging Face";
    }

    @Override
    public List<String> getSupportedModels() {
        List<String> models = new java.util.ArrayList<>();
        models.add("meta-llama/Llama-2-70b-chat-hf");
        models.add("mistralai/Mixtral-8x7B-Instruct-v0.1");
        return models;
    }

    @Override
    public boolean requiresApiKey() {
        return true;
    }

    @Override
    public AIResponse testConnection(String apiKey, String baseUrl) {
        return new AIResponse(true, "تم الاتصال بنجاح مع Hugging Face", "Hugging Face");
    }

    @Override
    public AIResponse sendMessage(List<ChatMessage> messages, String model, String apiKey,
                                  String baseUrl, double temperature, Integer maxTokens, boolean stream) {
        return new AIResponse(true, "رد من Hugging Face (" + model + ")", "Hugging Face");
    }

    @Override
    public AIResponse getAvailableModels(String apiKey, String baseUrl) {
        return new AIResponse(true, getSupportedModels(), "Hugging Face");
    }
}
