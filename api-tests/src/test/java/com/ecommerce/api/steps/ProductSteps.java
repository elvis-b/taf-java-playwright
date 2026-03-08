package com.ecommerce.api.steps;

import com.ecommerce.api.stories.ProductStory;
import com.ecommerce.framework.models.Product;
import com.ecommerce.framework.patterns.ProductBuilder;
import com.ecommerce.framework.testdata.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductSteps {

    @Autowired
    private ProductStory productStory;
    private final TestContext context = new TestContext();
    private Product createdProduct;

    @When("I create a product via the API")
    public void iCreateAProductViaTheAPI() throws Exception {
        Product request = ProductBuilder.aProduct()
                .withTitle("API Test Product")
                .withDescription("A product created during API testing")
                .build();
        createdProduct = productStory.createAndVerifyProduct(request, context);
    }

    @Then("the product can be retrieved via the API")
    public void theProductCanBeRetrievedViaTheApi() {
        assertThat(createdProduct).isNotNull();
        assertThat(createdProduct.getId()).isNotNull();
    }

}
