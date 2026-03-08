package com.ecommerce.framework.testdata;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * TestDataManager is responsible for managing test data across the framework. It provides methods to create, retrieve, and clean up test data.
 * It also integrates with ApiCleanupObserver and DbCleanupObserver to ensure that any test data created during API tests or database tests is properly cleaned up after the tests are executed.
 */

public class TestDataManager {

    private static final Logger LOGGER = LoggerFactory.getLogger(TestDataManager.class);

    private final Deque<TestDataObserver> observers = new ArrayDeque<>();

    public void registerObserver(TestDataObserver observer) {
        if (observer == null) {
            return;
        }
        observers.push(observer);
        LOGGER.debug("Registered test data observer: {}", observer.getClass().getSimpleName());
    }

    public void cleanup(TestContext context) {
        while (!observers.isEmpty()) {
            TestDataObserver observer = observers.pop();
            try {
                observer.onCleanup(context);
            } catch (Exception e) {
                LOGGER.error("Test data observer '{}' failed during cleanup", observer.getClass().getSimpleName(), e);
            }
        }
    }




}
