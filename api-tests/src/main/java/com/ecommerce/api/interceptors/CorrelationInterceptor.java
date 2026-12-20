package com.ecommerce.api.interceptors;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.UUID;

/**
 * Interceptor to add a unique correlation ID to each request for better traceability in logs.
 */

public class CorrelationInterceptor implements Interceptor {

    private static final String HEADER_NAME = "X-Correlation-ID";

    @NotNull
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request original = chain.request();
        if (original.header(HEADER_NAME) != null) {
            return chain.proceed(original);
        }
        String correlationId = UUID.randomUUID().toString();

        Request requestWithHeader = original.newBuilder()
                .header(HEADER_NAME, correlationId)
                .build();

        return chain.proceed(requestWithHeader);
    }

}
