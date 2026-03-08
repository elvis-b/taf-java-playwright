package com.ecommerce.framework.testdata;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * DbCleanupObserver is responsible for managing cleanup actions related to database operations during tests. It implements the TestDataObserver interface and provides a mechanism to register cleanup actions that will be executed after the test scenario is completed.
 * This class ensures that any database changes made during the test are properly cleaned up, preventing side effects on subsequent tests and maintaining data integrity.
 */

public class DbCleanupObserver implements TestDataObserver {

    private static final Logger LOGGER = LoggerFactory.getLogger(DbCleanupObserver.class);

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
                LOGGER.error("Database cleanup action failed for scenario '{}'", context.getScenarioName(), ex);
            }
        }
    }
}
