package com.ecommerce.api.config;

import com.ecommerce.api.clients.AuthService;
import com.ecommerce.api.clients.CartService;
import com.ecommerce.api.clients.ProductService;
import com.ecommerce.api.clients.RawApiService;
import com.ecommerce.api.clients.UserService;
import com.ecommerce.api.interceptors.AuthInterceptor;
import com.ecommerce.api.interceptors.CorrelationInterceptor;
import com.ecommerce.api.interceptors.LoggingInterceptor;
import com.ecommerce.api.interceptors.RetryInterceptor;
import com.ecommerce.framework.config.ApiProperties;
import com.ecommerce.framework.testdata.ApiCleanupObserver;
import com.ecommerce.framework.testdata.TestDataFactory;
import com.ecommerce.framework.testdata.TestDataManager;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

@Configuration
@ComponentScan(basePackages = {"com.ecommerce.api.stories", "com.ecommerce.framework.testdata"})
@EnableConfigurationProperties(ApiProperties.class)
public class ApiClientFactory {

    private final ApiProperties apiProperties;
    private final AtomicReference<String> tokenHolder = new AtomicReference<>(null);

    public ApiClientFactory(ApiProperties apiProperties) {
        this.apiProperties = apiProperties;
    }

    /** Updates the bearer token used by the auth interceptor. */
    public void setToken(String token) {
        tokenHolder.set(token);
    }

    /** Builds the shared OkHttp client with all configured interceptors. */
    @Bean
    public OkHttpClient okHttpClient() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        return new OkHttpClient.Builder()
                .connectTimeout(apiProperties.getTimeoutSeconds(), TimeUnit.SECONDS)
                .readTimeout(apiProperties.getTimeoutSeconds(), TimeUnit.SECONDS)
                .writeTimeout(apiProperties.getTimeoutSeconds(), TimeUnit.SECONDS)
                .addInterceptor(new CorrelationInterceptor())
                .addInterceptor(new AuthInterceptor(() -> tokenHolder.get()))
                .addInterceptor(new LoggingInterceptor())
                .addInterceptor(new RetryInterceptor(apiProperties.getRetryAttempts()))
                .addInterceptor(httpLoggingInterceptor)
                .build();
    }

    /** Builds the shared Retrofit instance used by all service clients. */
    @Bean
    public Retrofit retrofit(OkHttpClient okHttpClient) {
        return new Retrofit.Builder()
                .baseUrl(apiProperties.getBaseUrl())
                .client(okHttpClient)
                .addConverterFactory(JacksonConverterFactory.create())
                .build();
    }

    @Bean
    public ProductService productService(Retrofit retrofit) {
        return retrofit.create(ProductService.class);
    }

    @Bean
    public UserService userService(Retrofit retrofit) {
        return retrofit.create(UserService.class);
    }

    @Bean
    public CartService cartService(Retrofit retrofit) {
        return retrofit.create(CartService.class);
    }

    @Bean
    public AuthService authService(Retrofit retrofit) {
        return retrofit.create(AuthService.class);
    }

    @Bean
    public RawApiService rawApiService(Retrofit retrofit) {
        return retrofit.create(RawApiService.class);
    }

    @Bean
    public TestDataManager testDataManager() {
        return new TestDataManager();
    }

    @Bean
    public TestDataFactory testDataFactory() {
        return new TestDataFactory();
    }

    @Bean
    public ApiCleanupObserver apiCleanupObserver() {
        return new ApiCleanupObserver();
    }

}
