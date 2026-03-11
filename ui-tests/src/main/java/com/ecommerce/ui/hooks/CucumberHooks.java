package com.ecommerce.ui.hooks;

import com.ecommerce.framework.config.ApiProperties;
import com.ecommerce.framework.config.UiProperties;
import com.ecommerce.framework.testdata.ScenarioContext;
import com.ecommerce.framework.testdata.TestContext;
import com.ecommerce.framework.testdata.TestDataManager;
import com.ecommerce.reporting.AllureEnvironmentWriter;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.io.ByteArrayInputStream;


public class CucumberHooks {

    @Autowired
    private Browser browser;

    @Autowired
    private UiProperties uiProperties;

    @Autowired
    private ApiProperties apiProperties;

    @Autowired
    private TestDataManager testDataManager;

    @Autowired
    private ScenarioContext scenarioContext;

    @Autowired
    private TestContext testContext;

    private BrowserContext context;
    private Page page;

    @Before(order = 1)
    public void beforeScenario(Scenario scenario) {
        testContext.setScenarioName(scenario.getName());
        context = browser.newContext();
        page = context.newPage();
        page.navigate(uiProperties.getBaseUrl());
        String environment = System.getProperty("spring.profiles.active", "dev");
        try {
            AllureEnvironmentWriter.writeEnvironment(environment, apiProperties, uiProperties);
        } catch (Exception e) {
            System.err.println("Failed to write Allure environment info: " + e.getMessage());
        }
    }

    @After(order = 2)
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed() && page != null) {
            byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
            Allure.addAttachment("Failure screenshot", "image/png",
                    new ByteArrayInputStream(screenshot), "png");
        }

        testDataManager.cleanup(testContext);
        scenarioContext.clear();

        if (context != null) {
            context.close();
        }
    }

    public Page getPage() {
        return page;
    }
}

