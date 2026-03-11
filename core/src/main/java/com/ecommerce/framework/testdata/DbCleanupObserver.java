package com.ecommerce.framework.testdata;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Cleanup observer for database state created during tests.
 * <p>
 * Register a cleanup action anywhere a story or step writes to the DB:
 * {@code dbCleanupObserver.registerCleanupAction(() -> userRepository.deleteById(createdUser.getId()));}
 * <p>
 * The TestDataManager will drain and run all registered actions at the end of each scenario.
 * <p>
 * Note: no DB-backed stories exist yet — this is intentional scaffolding.
 * The "no usages" warning on registerCleanupAction will go away once the first DB story is added.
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
