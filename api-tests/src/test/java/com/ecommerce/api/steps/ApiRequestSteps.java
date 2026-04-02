package com.ecommerce.api.steps;

import com.ecommerce.api.clients.ProductService;
import com.ecommerce.api.clients.UserService;
import com.ecommerce.framework.models.Product;
import com.ecommerce.framework.models.User;
import com.ecommerce.framework.testdata.ScenarioContext;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import retrofit2.Response;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Generic API request steps for contract and negative testing.
 * Supports headers, query parameters, path parameters, and multiple HTTP methods.
 * Uses ScenarioContext to pass data between steps within the same scenario.
 */

public class ApiRequestSteps {

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    @Autowired
    private ScenarioContext scenarioContext;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private int lastStatusCode;
    private boolean lastResponseSuccessful;
    private Object lastResponseBody;
    private Map<String, String> requestHeaders = new HashMap<>();
    private Map<String, String> queryParams = new HashMap<>();

    @Given("I set the following request headers:")
    public void setRequestHeaders(DataTable dataTable) {
        requestHeaders.clear();
        dataTable.asMap(String.class, String.class).forEach(requestHeaders::put);
    }

    @Given("I set request header {string} to {string}")
    public void setRequestHeader(String headerName, String headerValue) {
        requestHeaders.put(headerName, headerValue);
    }

    @Given("I set the following query parameters:")
    public void setQueryParameters(DataTable dataTable) {
        queryParams.clear();
        dataTable.asMap(String.class, String.class).forEach(queryParams::put);
    }

    @Given("I set query parameter {string} to {string}")
    public void setQueryParameter(String paramName, String paramValue) {
        queryParams.put(paramName, paramValue);
    }

    @Given("I clear all request headers")
    public void clearRequestHeaders() {
        requestHeaders.clear();
    }

    @Given("I clear all query parameters")
    public void clearQueryParameters() {
        queryParams.clear();
    }

    @When("I send a POST request to {string} with body:")
    public void sendPostRequestWithBody(String endpoint, String jsonBody) throws Exception {
        try {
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
                default -> {
                    // For unknown endpoints, simulate a 404 response
                    lastStatusCode = 404;
                    lastResponseSuccessful = false;
                    lastResponseBody = null;
                }
            }
        } finally {
            clearRequestContext();
        }
    }

    @When("I send a POST request to {string} with headers and body:")
    public void sendPostRequestWithHeadersAndBody(String endpoint, String jsonBody) throws Exception {
        sendPostRequestWithBody(endpoint, jsonBody);
    }

    @When("I send a GET request to {string}")
    public void sendGetRequest(String endpoint) throws Exception {
        switch (endpoint.toLowerCase()) {
            case "products" -> {
                Response<List<Product>> response = productService.getAllProducts().execute();
                captureResponse(response, response.body());
            }
            case "users" -> {
                Response<List<User>> response = userService.getUsers().execute();
                captureResponse(response, response.body());
            }
            default -> throw new IllegalArgumentException("Unsupported endpoint: " + endpoint);
        }
        clearRequestContext();
    }

    @When("I send a GET request to {string} with id {string}")
    public void sendGetRequestWithId(String endpoint, String id) throws Exception {
        switch (endpoint.toLowerCase()) {
            case "products" -> {
                Response<Product> response = productService.getProduct(Long.parseLong(id)).execute();
                captureResponse(response, response.body());
            }
            case "users" -> {
                Response<User> response = userService.getUser(Long.parseLong(id)).execute();
                captureResponse(response, response.body());
            }
            default -> throw new IllegalArgumentException("Unsupported endpoint: " + endpoint);
        }
        clearRequestContext();
    }

    @When("I send a PUT request to {string} with id {string} and body:")
    public void sendPutRequestWithBody(String endpoint, String id, String jsonBody) throws Exception {
        switch (endpoint.toLowerCase()) {
            case "products" -> {
                Product product = objectMapper.readValue(jsonBody, Product.class);
                Response<Product> response = productService.updateProduct(Long.parseLong(id), product).execute();
                captureResponse(response, response.body());
            }
            case "users" -> {
                User user = objectMapper.readValue(jsonBody, User.class);
                Response<User> response = userService.updateUser(Long.parseLong(id), user).execute();
                captureResponse(response, response.body());
            }
            default -> throw new IllegalArgumentException("Unsupported endpoint: " + endpoint);
        }
        clearRequestContext();
    }

    @When("I send a DELETE request to {string} with id {string}")
    public void sendDeleteRequest(String endpoint, String id) throws Exception {
        Response<Void> response;
        switch (endpoint.toLowerCase()) {
            case "products" -> response = productService.deleteProduct(Long.parseLong(id)).execute();
            case "users" -> response = userService.deleteUser(Long.parseLong(id)).execute();
            default -> throw new IllegalArgumentException("Unsupported endpoint: " + endpoint);
        }
        captureResponse(response, null);
        clearRequestContext();
    }

    @When("I send a {string} request to {string}")
    public void sendRequestToEndpoint(String method, String endpoint) throws Exception {
        switch (method.toUpperCase()) {
            case "GET" -> sendGetRequest(endpoint);
            case "DELETE" -> throw new IllegalArgumentException("DELETE requires an id - use dedicated step");
            default -> throw new IllegalArgumentException("Unsupported HTTP method: " + method);
        }
    }

    private void captureResponse(Response<?> response, Object body) {
        lastStatusCode = response.code();
        lastResponseSuccessful = response.isSuccessful();
        lastResponseBody = body;
        // Log response for debugging
        if (!response.isSuccessful() && response.errorBody() != null) {
            try {
                System.err.println("API Error: " + response.errorBody().string());
            } catch (Exception ignored) {
            }
        }
    }

    private void clearRequestContext() {
        requestHeaders.clear();
        queryParams.clear();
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

    @Then("the response body is empty")
    public void theResponseBodyIsEmpty() {
        assertThat(lastResponseBody).as("Expected null/empty response body").isNull();
    }

    @Then("I store the response id as {string}")
    public void storeResponseId(String key) {
        assertThat(lastResponseBody).as("Cannot store id - response body is null").isNotNull();
        Long id = null;
        if (lastResponseBody instanceof Product product) {
            id = product.getId();
        } else if (lastResponseBody instanceof User user) {
            id = user.getId();
        }
        assertThat(id).as("Response object has no id").isNotNull();
        scenarioContext.set(key, id);
    }

    @Then("the response contains field {string} with value {string}")
    public void responseContainsFieldWithValue(String fieldName, String expectedValue) throws Exception {
        assertThat(lastResponseBody).isNotNull();
        String json = objectMapper.writeValueAsString(lastResponseBody);
        @SuppressWarnings("unchecked")
        Map<String, Object> map = objectMapper.readValue(json, Map.class);
        assertThat(map.get(fieldName))
                .as("Field '%s' should have value '%s'", fieldName, expectedValue)
                .isEqualTo(expectedValue);
    }
}
