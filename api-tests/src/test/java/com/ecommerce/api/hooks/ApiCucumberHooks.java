package com.ecommerce.api.hooks;

import com.ecommerce.framework.testdata.ScenarioContext;
import com.ecommerce.framework.testdata.TestContext;
import com.ecommerce.framework.testdata.TestDataManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Sets the scenario name before each scenario, then triggers cleanup and clears
 * the scenario context after each scenario.
 */
public class ApiCucumberHooks {

    @Autowired
    private TestDataManager testDataManager;

    @Autowired
    private ScenarioContext scenarioContext;

    @Autowired
    private TestContext testContext;

    @Before(order = 1)
    public void beforeScenario(Scenario scenario) {
        testContext.setScenarioName(scenario.getName());
    }

    @After(order = 1)
    public void afterScenario() {
        testDataManager.cleanup(testContext);
        scenarioContext.clear();
    }
}
