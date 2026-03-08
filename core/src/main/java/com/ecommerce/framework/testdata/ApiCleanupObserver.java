package com.ecommerce.framework.testdata;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ApiCleanupObserver is responsible for managing cleanup actions related to API operations during tests. It implements the TestDataObserver interface and provides a mechanism to register cleanup actions that will be executed after the test scenario is completed.
 * This class ensures that any API-related changes made during the test are properly cleaned up, preventing side effects on subsequent tests and maintaining the integrity of the testing environment.
 */

public class ApiCleanupObserver implements TestDataObserver {

    private static final Logger LOGGER = LoggerFactory.getLogger(ApiCleanupObserver.class);

    private final Deque<Runnable> cleanupActions = new ArrayDeque<>();

    public void registerCleanupAction(Runnable action) {
        if (action != null) {
            cleanupActions.push(action);
        }
    }

    @Override
    public void onCleanup(TestContext context) {
        while (!cleanupActions.isEmpty()) {
            Runnable action = cleanupActions.pop();
            try {
                action.run();
            } catch (Exception ex) {
                LOGGER.error("API cleanup action failed for scenario '{}'", context.getScenarioName(), ex);
            }
        }
    }
}
