package com.ecommerce.api.steps;

import com.ecommerce.api.clients.ProductService;
import com.ecommerce.api.clients.UserService;
import com.ecommerce.framework.models.Product;
import com.ecommerce.framework.models.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import retrofit2.Response;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Generic API request steps for contract and negative testing.
 * Accepts raw JSON via a Cucumber DocString so each scenario can craft
 * the exact payload it needs without requiring a dedicated Java step.
 */
public class ApiRequestSteps {

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private int lastStatusCode;
    private boolean lastResponseSuccessful;
    private Object lastResponseBody;

    @When("I send a POST request to {string} with body:")
    public void sendPostRequestWithBody(String endpoint, String jsonBody) throws Exception {
        switch (endpoint.toLowerCase()) {
            case "products" -> {
                Product product = objectMapper.readValue(jsonBody, Product.class);
                Response<Product> response = productService.createProduct(product).execute();
                captureResponse(response, response.body());
            }
            case "users" -> {
                User user = objectMapper.readValue(jsonBody, User.class);
                Response<User> response = userService.createUser(user).execute();
                captureResponse(response, response.body());
            }
            default -> throw new IllegalArgumentException(
                    "Unsupported endpoint: '" + endpoint + "'. Supported: products, users");
        }
    }

    private void captureResponse(Response<?> response, Object body) {
        lastStatusCode = response.code();
        lastResponseSuccessful = response.isSuccessful();
        lastResponseBody = body;
    }

    @Then("the API response status is {int}")
    public void theApiResponseStatusIs(int expectedStatus) {
        assertThat(lastStatusCode)
                .as("Expected HTTP %d but got %d", expectedStatus, lastStatusCode)
                .isEqualTo(expectedStatus);
    }

    @Then("the API response is successful")
    public void theApiResponseIsSuccessful() {
        assertThat(lastResponseSuccessful)
                .as("Expected a 2xx response but got HTTP %d", lastStatusCode)
                .isTrue();
    }

    @Then("the API response is not successful")
    public void theApiResponseIsNotSuccessful() {
        assertThat(lastResponseSuccessful)
                .as("Expected a non-2xx response but got HTTP %d", lastStatusCode)
                .isFalse();
    }

    @Then("the response body contains a valid id")
    public void theResponseBodyContainsAValidId() {
        assertThat(lastResponseBody).isNotNull();
        if (lastResponseBody instanceof Product product) {
            assertThat(product.getId()).as("Product id should not be null").isNotNull();
        } else if (lastResponseBody instanceof User user) {
            assertThat(user.getId()).as("User id should not be null").isNotNull();
        }
    }
}
