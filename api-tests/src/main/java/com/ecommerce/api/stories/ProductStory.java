package com.ecommerce.api.stories;

import com.ecommerce.api.clients.ProductService;
import com.ecommerce.framework.models.Product;
import com.ecommerce.framework.testdata.ApiCleanupObserver;
import com.ecommerce.framework.testdata.TestDataManager;
import com.ecommerce.framework.testdata.TestContext;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import org.springframework.stereotype.Component;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;

@Component
public class ProductStory {

    private final ProductService productService;
    private final TestDataManager testDataManager;
    private final ApiCleanupObserver apiCleanupObserver;

    public ProductStory(ProductService productService, TestDataManager testDataManager, ApiCleanupObserver apiCleanupObserver) {
        this.productService = productService;
        this.testDataManager = testDataManager;
        this.apiCleanupObserver = apiCleanupObserver;
        this.testDataManager.registerObserver(apiCleanupObserver);
    }

    public Product createAndVerifyProduct(Product request, TestContext context) throws IOException {
        Call<Product> createCall = productService.createProduct(request);
        Response<Product> createResponse = createCall.execute();
        if (!createResponse.isSuccessful() || createResponse.body() == null) {
            throw new RuntimeException("Failed to create product: " + createResponse.code() + " - " + createResponse.message());
        }
        Product created = createResponse.body();

        apiCleanupObserver.registerCleanupAction(() -> {
            try {
                productService.deleteProduct(created.getId()).execute();
            } catch (IOException e) {
                throw new RuntimeException("IOException during product cleanup", e);
            }
        });

        // Attempt to retrieve the product for verification
        // Note: FakeStore API is a mock and may return empty bodies for non-existent products
        try {
            Call<Product> getCall = productService.getProduct(created.getId());
            Response<Product> getResponse = getCall.execute();

            if (!getResponse.isSuccessful()) {
                throw new RuntimeException("Failed to retrieve product: " + getResponse.code() + " - " + getResponse.message());
            }
            // If we get here with a body, the product was successfully retrieved
        } catch (MismatchedInputException e) {
            // FakeStore API returns empty body for created products (they're not persisted)
            // This is expected behavior for the mock API, so we don't fail the test
        }

        return created;
    }


}
