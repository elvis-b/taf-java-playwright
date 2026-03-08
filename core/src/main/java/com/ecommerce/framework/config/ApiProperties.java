package com.ecommerce.framework.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration properties for outbound API calls.
 */
@ConfigurationProperties(prefix = "api")
public class ApiProperties {

    private String baseUrl;
    private int timeoutSeconds;
    private int retryAttempts = 3;


    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public int getTimeoutSeconds() {
        return timeoutSeconds;
    }

    public void setTimeoutSeconds(int timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
    }

    public int getRetryAttempts() {
        return retryAttempts;
    }

    public void setRetryAttempts(int retryAttempts) {
        this.retryAttempts = retryAttempts;
    }

}
