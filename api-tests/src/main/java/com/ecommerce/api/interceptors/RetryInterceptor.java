package com.ecommerce.api.interceptors;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;


/**
 * OkHttp interceptor that retries requests on 5xx responses and network errors
 * using a simple exponential backoff strategy.
 */

public class RetryInterceptor implements Interceptor {

    private static final Logger LOGGER = LoggerFactory.getLogger(RetryInterceptor.class);
    private final int maxAttempts;

    public RetryInterceptor(int maxAttempts) {
        if (maxAttempts < 1) {
            throw new IllegalArgumentException("maxAttempts must be at least 1");
        }
        this.maxAttempts = maxAttempts;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        int attempt = 0;
        long backOffDelay = 1000; // initial backoff delay in milliseconds

        while (true) {
            try {
                Response response = chain.proceed(request);
                if (!isRetryableStatus(response.code()) || attempt >= maxAttempts - 1) {
                    return response;
                } else {
                    LOGGER.warn("Request failed with status {}. Retrying attempt {}/{}", response.code(), attempt + 1, maxAttempts);
                    response.close(); // OkHttp refuses the next proceed() while this one is open
                }
            } catch (IOException e) {
                if (attempt >= maxAttempts - 1) {
                    throw e; // rethrow after max attempts
                }
                LOGGER.warn("Request failed with IOException: {}. Retrying attempt {}/{}", e.getMessage(), attempt + 1, maxAttempts);
            }

            sleep(backOffDelay);
            backOffDelay *= 2;
            attempt++;
        }
    }

    private static boolean isRetryableStatus(int status) {
        return status >= 500 && status < 600;
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
