package com.nova.assistant.model;

import java.util.List;

/**
 * نتيجة استجابة الذكاء الاصطناعي
 */
public class AIResponse {
    private boolean success;
    private String content;
    private String error;
    private String model;
    private String provider;
    private Integer tokensUsed;
    private Long responseTime;
    private List<String> models;

    public AIResponse(boolean success) {
        this.success = success;
    }

    public AIResponse(boolean success, String content, String provider) {
        this.success = success;
        this.content = content;
        this.provider = provider;
    }

    public AIResponse(boolean success, String error, String provider) {
        this.success = success;
        this.error = error;
        this.provider = provider;
    }

    public AIResponse(boolean success, List<String> models, String provider) {
        this.success = success;
        this.models = models;
        this.provider = provider;
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getProvider() { return provider; }
    public void setProvider(String provider) { this.provider = provider; }

    public Integer getTokensUsed() { return tokensUsed; }
    public void setTokensUsed(Integer tokensUsed) { this.tokensUsed = tokensUsed; }

    public Long getResponseTime() { return responseTime; }
    public void setResponseTime(Long responseTime) { this.responseTime = responseTime; }

    public List<String> getModels() { return models; }
    public void setModels(List<String> models) { this.models = models; }
}
