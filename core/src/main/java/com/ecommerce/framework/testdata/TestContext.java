package com.ecommerce.framework.testdata;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Context object shared with test data observers during cleanup.
 * The context can hold scenario-level metadata such as scenario name,
 * tags, or arbitrary attributes required by cleanup implementations.
 *
 */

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
