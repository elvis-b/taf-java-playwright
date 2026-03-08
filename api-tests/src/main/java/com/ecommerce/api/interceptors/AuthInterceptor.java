package com.ecommerce.api.interceptors;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.Objects;
import java.util.function.Supplier;

public class AuthInterceptor implements Interceptor {

    private final Supplier<String> tokenSupplier;

    public AuthInterceptor(Supplier<String> tokenSupplier) {
        this.tokenSupplier = Objects.requireNonNull(tokenSupplier, "Token supplier cannot be null");
    }

    @NotNull
    @Override
    public Response intercept(Chain chain) throws IOException {
        String token = tokenSupplier.get();
        Request original = chain.request();

        Request.Builder builder = original.newBuilder();
        if (token != null && !token.isEmpty()) {
            builder.header("Authorization", "Bearer " + token);
        }

        return chain.proceed(builder.build());
    }
}
