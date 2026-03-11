package com.ecommerce.ui.config;

import com.ecommerce.framework.config.ApiProperties;
import com.ecommerce.framework.config.UiProperties;
import com.ecommerce.framework.testdata.TestDataFactory;
import com.ecommerce.framework.testdata.TestDataManager;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({UiProperties.class, ApiProperties.class})
@ComponentScan(basePackages = {"com.ecommerce.ui", "com.ecommerce.framework.testdata"})
public class PlaywrightConfig {

    private final UiProperties uiProperties;

    public PlaywrightConfig(UiProperties uiProperties) {
        this.uiProperties = uiProperties;
    }

    @Bean
    public TestDataManager testDataManager() {
        return new TestDataManager();
    }

    @Bean
    public TestDataFactory testDataFactory() {
        return new TestDataFactory();
    }

    @Bean(destroyMethod = "close")
    public Playwright playwright() {
        return Playwright.create();
    }

    @Bean(destroyMethod = "close")
    public Browser browser(Playwright playwright) {
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(uiProperties.isHeadless())
                .setSlowMo(uiProperties.getSlowMoMs());

        String browserName = uiProperties.getBrowser();
        if (browserName == null) {
            throw new IllegalArgumentException("Browser type must be specified in configuration");
        }
        switch (browserName.toLowerCase()) {
            case "chromium":
                return playwright.chromium().launch(options);
            case "firefox":
                return playwright.firefox().launch(options);
            case "webkit":
                return playwright.webkit().launch(options);
            default:
                throw new IllegalArgumentException("Unsupported browser type: " + browserName);
        }
    }

}
