package com.nova.assistant.ai;

import android.content.Context;

import com.nova.assistant.model.AIProvider;
import com.nova.assistant.model.AIResponse;
import com.nova.assistant.model.ChatMessage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * المحرك الموحد للذكاء الاصطناعي
 * يدير جميع مزودي الذكاء الاصطناعي ويدعم التبديل بينهم
 */
public class AIEngineManager {

    private final Map<String, AIProviderInterface> providers = new HashMap<>();
    private final Context context;
    private AIProvider currentProvider;

    public AIEngineManager(Context context) {
        this.context = context;
        registerDefaultProviders();
    }

    private void registerDefaultProviders() {
        registerProvider(new OpenAIProvider());
        registerProvider(new AnthropicProvider());
        registerProvider(new GoogleGeminiProvider());
        registerProvider(new DeepSeekProvider());
        registerProvider(new GroqProvider());
        registerProvider(new OpenRouterProvider());
        registerProvider(new HuggingFaceProvider());
        registerProvider(new OllamaProvider());
        registerProvider(new PerplexityProvider());
    }

    public void registerProvider(AIProviderInterface provider) {
        providers.put(provider.getProviderName(), provider);
    }

    public AIProviderInterface getProvider(String name) {
        return providers.get(name);
    }

    public List<String> getProviderNames() {
        return new ArrayList<>(providers.keySet());
    }

    public AIResponse testConnection(String providerName, String apiKey, String baseUrl) {
        AIProviderInterface provider = providers.get(providerName);
        if (provider == null) {
            return new AIResponse(false, "المزود غير مسجل", providerName);
        }
        try {
            return provider.testConnection(apiKey, baseUrl);
        } catch (Exception e) {
            return new AIResponse(false, e.getMessage(), providerName);
        }
    }

    public AIResponse sendMessage(String providerName,
                                  List<ChatMessage> messages,
                                  String model,
                                  String apiKey,
                                  String baseUrl,
                                  double temperature,
                                  Integer maxTokens,
                                  boolean stream) {
        AIProviderInterface provider = providers.get(providerName);
        if (provider == null) {
            return new AIResponse(false, "المزود غير مسجل", providerName);
        }
        try {
            return provider.sendMessage(messages, model, apiKey, baseUrl, temperature, maxTokens, stream);
        } catch (Exception e) {
            return new AIResponse(false, e.getMessage(), providerName);
        }
    }

    public AIResponse getAvailableModels(String providerName, String apiKey, String baseUrl) {
        AIProviderInterface provider = providers.get(providerName);
        if (provider == null) {
            return new AIResponse(false, "المزود غير مسجل", providerName);
        }
        try {
            return provider.getAvailableModels(apiKey, baseUrl);
        } catch (Exception e) {
            return new AIResponse(false, e.getMessage(), providerName);
        }
    }

    public AIProvider getCurrentProvider() {
        return currentProvider;
    }

    public void setCurrentProvider(AIProvider provider) {
        this.currentProvider = provider;
    }

    public List<AIProviderInterface> getAllProviders() {
        return new ArrayList<>(providers.values());
    }
}
