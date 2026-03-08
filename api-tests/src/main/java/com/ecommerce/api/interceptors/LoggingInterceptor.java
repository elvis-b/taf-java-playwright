package com.ecommerce.api.interceptors;

import com.ecommerce.framework.utils.DataMasker;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class LoggingInterceptor implements Interceptor {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingInterceptor.class);

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        long startTime = System.nanoTime();

        // Log request details
        String requestBody = null;
        if (request.body() != null) {
            Buffer buffer = new Buffer();
            request.body().writeTo(buffer);
            requestBody = buffer.readUtf8();
        }

        LOGGER.info("Request: {} {} - Body: {}",
                request.method(),
                request.url(),
                DataMasker.maskSensitive(requestBody));

        Response response = chain.proceed(request);
        long durationMs = (System.nanoTime() - startTime) / 1_000_000;

        // Log response details
        ResponseBody responseBody = response.body();
        String bodyString = responseBody != null ? responseBody.string() : null;
        LOGGER.info("Response: {} {} - Status: {} - Duration: {} ms - Body: {}",
                request.method(),
                request.url(),
                response.code(),
                durationMs,
                DataMasker.maskSensitive(bodyString));

        // To ensure the response body can be read again by downstream, we need to create a new response with the original body
        ResponseBody newResponseBody = responseBody != null ? ResponseBody.create(bodyString, responseBody.contentType()) : null;
        return response.newBuilder().body(newResponseBody).build();
    }


}
