package com.nova.assistant.model;

import java.io.Serializable;

/**
 * مزود الذكاء الاصطناعي
 */
public class AIProvider implements Serializable {
    private String id;
    private String name;
    private String baseUrl;
    private String apiKey;
    private boolean isActive;
    private String defaultModel;
    private long createdAt;
    private Long lastTested;
    private ConnectionStatus connectionStatus;

    public AIProvider() {
        this.id = java.util.UUID.randomUUID().toString();
        this.createdAt = System.currentTimeMillis();
        this.connectionStatus = ConnectionStatus.UNKNOWN;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }

    public String getApiKey() { return apiKey; }
    public void setApiKey(String apiKey) { this.apiKey = apiKey; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public String getDefaultModel() { return defaultModel; }
    public void setDefaultModel(String defaultModel) { this.defaultModel = defaultModel; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }

    public Long getLastTested() { return lastTested; }
    public void setLastTested(Long lastTested) { this.lastTested = lastTested; }

    public ConnectionStatus getConnectionStatus() { return connectionStatus; }
    public void setConnectionStatus(ConnectionStatus connectionStatus) { this.connectionStatus = connectionStatus; }
}
