package com.ecommerce.framework.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.function.Predicate;

/**
 * Utility class for executing actions with retry logic. It provides a method to execute a given action and automatically retry it based on specified conditions such as maximum attempts, initial backoff duration, and a predicate to determine if an exception is retryable.
 * This class is designed to handle transient failures in operations such as network calls or database interactions, allowing for more resilient code by automatically retrying failed operations.
 */

public class RetryUtil {

    public static final Logger LOGGER = LoggerFactory.getLogger(RetryUtil.class);

    private RetryUtil() {
    }

    /**
     * Executes the given action with retry logic based on the specified parameters.
     *
     * @param action          The action to be executed, represented as a Callable.
     * @param maxAttempts     The maximum number of attempts to execute the action. Must be non-negative.
     * @param initialBackoff  The initial backoff duration before retrying. Must not be null.
     * @param retryPredicate  A predicate that determines whether an exception is retryable. Must not be null.
     * @param <T>             The type of the result returned by the action.
     * @return The result of the action if it succeeds within the allowed attempts.
     * @throws Exception If the action fails after all attempts or if a non-retryable exception is encountered.
     */

    public static <T> T executeWithRetry(Callable<T> action,
                                         int maxAttempts,
                                         Duration initialBackoff,
                                         Predicate<Exception> retryPredicate) throws Exception {
        Objects.requireNonNull(action, "Action cannot be null");
        Objects.requireNonNull(initialBackoff, "Initial backoff cannot be null");
        Objects.requireNonNull(retryPredicate, "Retry predicate cannot be null");

        if (maxAttempts < 0) {
            throw new IllegalArgumentException("Max attempts must be non-negative");
        }

        int attempt = 1;
        Duration backoff = initialBackoff;

        while (true) {
            try {
                return action.call();
            } catch (Exception ex) {
                boolean canRetry = attempt < maxAttempts && retryPredicate.test(ex);
                LOGGER.warn("Attempt {} failed: {}", attempt, ex.getMessage());
                if (!canRetry) {
                    LOGGER.error("Max attempts reached or exception not retryable. Failing with exception: {}", ex.getMessage());
                    throw ex;
                }
                sleep(backoff);
                backoff = backoff.multipliedBy(2); // Exponential backoff
                attempt++;
            }
        }
    }

    private static void sleep(Duration duration) {
        try {
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
        }
    }

}
