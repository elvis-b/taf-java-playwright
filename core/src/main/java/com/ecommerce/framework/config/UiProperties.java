package com.ecommerce.framework.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration properties for UI test automation.
 */
@ConfigurationProperties(prefix = "ui")
public class UiProperties {

    private String baseUrl;
    private String browser;
    private boolean headless;
    private long slowMoMs;
    private String defaultUser;
    private String defaultPassword;


    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String getBrowser() {
        return browser;
    }

    public void setBrowser(String browser) {
        this.browser = browser;
    }

    public boolean isHeadless() {
        return headless;
    }

    public void setHeadless(boolean headless) {
        this.headless = headless;
    }

    public long getSlowMoMs() {
        return slowMoMs;
    }

    public void setSlowMoMs(long slowMoMs) {
        this.slowMoMs = slowMoMs;
    }

    public String getDefaultUser() {
        return defaultUser;
    }

    public void setDefaultUser(String defaultUser) {
        this.defaultUser = defaultUser;
    }

    public String getDefaultPassword() {
        return defaultPassword;
    }

    public void setDefaultPassword(String defaultPassword) {
        this.defaultPassword = defaultPassword;
    }

}
