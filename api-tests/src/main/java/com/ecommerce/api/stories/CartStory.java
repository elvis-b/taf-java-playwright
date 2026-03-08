package com.ecommerce.api.stories;

import com.ecommerce.api.clients.CartService;
import com.ecommerce.framework.testdata.ApiCleanupObserver;
import com.ecommerce.framework.testdata.TestContext;
import com.ecommerce.framework.testdata.TestDataManager;
import org.springframework.stereotype.Component;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.Map;

/**
 * Facade encapsulating common cart-related API flows.
 */

@Component
public class CartStory {

    private final CartService cartService;
    private final TestDataManager testDataManager;
    private final ApiCleanupObserver apiCleanupObserver;

    public CartStory(CartService cartService, TestDataManager testDataManager, ApiCleanupObserver apiCleanupObserver) {
        this.cartService = cartService;
        this.testDataManager = testDataManager;
        this.apiCleanupObserver = apiCleanupObserver;
        this.testDataManager.registerObserver(apiCleanupObserver);
    }

    public Map<String, Object> createCart(Map<String, Object> payload, TestContext testContext) throws IOException {
        Call<Map<String, Object>> call = cartService.createCart(payload);
        Response<Map<String, Object>> response = call.execute();
        if (!response.isSuccessful() || response.body() == null) {
            throw new RuntimeException("Failed to create cart: " + response.code() + " - " + response.message());
        }
        Map<String, Object> created = response.body();

        apiCleanupObserver.registerCleanupAction(() -> { // action to delete cart
        });

        return created;

    }
}
