package com.ecommerce.api.steps;

import com.ecommerce.api.stories.ProductStory;
import com.ecommerce.framework.models.Product;
import com.ecommerce.framework.patterns.ProductBuilder;
import com.ecommerce.framework.testdata.ScenarioContext;
import com.ecommerce.framework.testdata.TestContext;
import com.ecommerce.framework.testdata.TestDataFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductSteps {

    @Autowired
    private ProductStory productStory;

    @Autowired
    private TestDataFactory testDataFactory;

    @Autowired
    private ScenarioContext scenarioContext;

    @Autowired
    private TestContext context;

    @When("I create a product via the API")
    public void iCreateAProductViaTheAPI() throws Exception {
        Product created = productStory.createAndVerifyProduct(testDataFactory.randomProduct(), context);
        scenarioContext.set("createdProduct", created);
    }

    @Then("the product can be retrieved via the API")
    public void theProductCanBeRetrievedViaTheApi() {
        Product created = scenarioContext.get("createdProduct", Product.class);
        assertThat(created).isNotNull();
        assertThat(created.getId()).isNotNull();
    }

    @When("I create a product with the following details:")
    public void createProductWithDetails(Map<String, String> productData) throws Exception {
        Product base = testDataFactory.randomProduct();

        Product product = ProductBuilder.aProduct()
                .withTitle(productData.getOrDefault("title", base.getTitle()))
                .withDescription(productData.getOrDefault("description", base.getDescription()))
                .withPrice(productData.containsKey("price")
                        ? new BigDecimal(productData.get("price"))
                        : base.getPrice())
                .withCategory(productData.getOrDefault("category", base.getCategory()))
                .build();

        Product created = productStory.createAndVerifyProduct(product, context);
        scenarioContext.set("createdProduct", created);
    }

    @Then("the product is created with title {string}")
    public void theProductIsCreatedWithTitle(String expectedTitle) {
        Product created = scenarioContext.get("createdProduct", Product.class);
        assertThat(created).isNotNull();
        assertThat(created.getTitle()).isEqualTo(expectedTitle);
    }
}
