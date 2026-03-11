package com.ecommerce.framework.testdata;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Shared scenario-level context passed to cleanup observers.
 * Holds the scenario name and any arbitrary attributes set by steps or stories.
 * Scoped to "cucumber-glue" so the same instance is shared across all step classes
 * within a scenario, including the hooks that trigger cleanup.
 */
@Component
@Scope("cucumber-glue")
public class TestContext {

    private String scenarioName;
    private final Map<String, Object> attributes = new HashMap<>();

    public String getScenarioName() {
        return scenarioName;
    }

    public void setScenarioName(String scenarioName) {
        this.scenarioName = scenarioName;
    }

    public void putAttribute(String key, Object value) {
        attributes.put(key, value);
    }

    public Object getAttribute(String key) {
        return attributes.get(key);
    }

    public Map<String, Object> getAttributes() {
        return Collections.unmodifiableMap(attributes);
    }



}
