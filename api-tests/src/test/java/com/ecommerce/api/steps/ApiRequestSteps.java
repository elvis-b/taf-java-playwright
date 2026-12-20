package com.ecommerce.api.steps;

import com.ecommerce.api.clients.RawApiService;
import com.ecommerce.framework.testdata.ScenarioContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.springframework.beans.factory.annotation.Autowired;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Generic API request steps for contract and negative testing.
 * Supports headers, query parameters, path parameters, and multiple HTTP methods.
 * Uses ScenarioContext to pass data between steps within the same scenario.
 */

public class ApiRequestSteps {

    private static final MediaType JSON = MediaType.get("application/json");

    @Autowired
    private RawApiService rawApiService;

    @Autowired
    private ScenarioContext scenarioContext;

    private final ObjectMapper objectMapper = new ObjectMapper();
    private int lastStatusCode;
    private String lastResponseBody;
    private Request lastRequest;
    private final Map<String, String> requestHeaders = new HashMap<>();
    private final Map<String, String> queryParams = new HashMap<>();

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
    public void sendPostRequestWithBody(String endpoint, String jsonBody) throws IOException {
        send(rawApiService.post(endpoint, requestHeaders, queryParams, jsonBody(jsonBody)));
    }

    @When("I send a GET request to {string}")
    public void sendGetRequest(String endpoint) throws IOException {
        send(rawApiService.get(endpoint, requestHeaders, queryParams));
    }

    @When("I send a GET request to {string} with id {string}")
    public void sendGetRequestWithId(String endpoint, String id) throws IOException {
        send(rawApiService.get(path(endpoint, id), requestHeaders, queryParams));
    }

    @When("I send a PUT request to {string} with id {string} and body:")
    public void sendPutRequestWithBody(String endpoint, String id, String jsonBody) throws IOException {
        send(rawApiService.put(path(endpoint, id), requestHeaders, queryParams, jsonBody(jsonBody)));
    }

    @When("I send a DELETE request to {string} with id {string}")
    public void sendDeleteRequest(String endpoint, String id) throws IOException {
        send(rawApiService.delete(path(endpoint, id), requestHeaders, queryParams));
    }

    private void send(Call<ResponseBody> call) throws IOException {
        lastRequest = call.request();
        Response<ResponseBody> response = call.execute();
        lastStatusCode = response.code();
        try (ResponseBody body = response.isSuccessful() ? response.body() : response.errorBody()) {
            lastResponseBody = body == null ? "" : body.string();
        }
        requestHeaders.clear();
        queryParams.clear();
    }

    private static RequestBody jsonBody(String json) {
        return RequestBody.create(json, JSON);
    }

    /** Builds "endpoint/id", where an id written as {key} is read from the scenario context. */
    private String path(String endpoint, String id) {
        if (id.startsWith("{") && id.endsWith("}")) {
            id = String.valueOf(scenarioContext.get(id.substring(1, id.length() - 1), Long.class));
        }
        return endpoint + "/" + id;
    }

    private JsonNode responseJson() throws IOException {
        assertThat(lastResponseBody).as("Response body").isNotBlank();
        return objectMapper.readTree(lastResponseBody);
    }

    @Then("the request was sent with header {string} set to {string}")
    public void theRequestWasSentWithHeader(String name, String value) {
        assertThat(lastRequest.header(name)).as("Request header '%s'", name).isEqualTo(value);
    }

    @Then("the request was sent with query parameter {string} set to {string}")
    public void theRequestWasSentWithQueryParameter(String name, String value) {
        assertThat(lastRequest.url().queryParameter(name)).as("Query parameter '%s'", name).isEqualTo(value);
    }

    @Then("the API response status is {int}")
    public void theApiResponseStatusIs(int expectedStatus) {
        assertThat(lastStatusCode).as("HTTP status").isEqualTo(expectedStatus);
    }

    @Then("the API response is successful")
    public void theApiResponseIsSuccessful() {
        assertThat(lastStatusCode).as("HTTP status").isBetween(200, 299);
    }

    @Then("the API response is not successful")
    public void theApiResponseIsNotSuccessful() {
        assertThat(lastStatusCode).as("HTTP status").isGreaterThanOrEqualTo(400);
    }

    @Then("the response body contains a valid id")
    public void theResponseBodyContainsAValidId() throws IOException {
        assertThat(responseJson().path("id").asLong()).as("Response id").isPositive();
    }

    @Then("the response is a list of at most {int} items")
    public void theResponseIsAListOfAtMost(int max) throws IOException {
        JsonNode json = responseJson();
        assertThat(json.isArray()).as("Response is a JSON array").isTrue();
        assertThat(json.size()).as("Number of items").isBetween(1, max);
    }

    @Then("I store the first response id as {string}")
    public void storeFirstResponseId(String key) throws IOException {
        scenarioContext.set(key, responseJson().path(0).path("id").asLong());
    }

    @Then("I store the response id as {string}")
    public void storeResponseId(String key) throws IOException {
        theResponseBodyContainsAValidId();
        scenarioContext.set(key, responseJson().path("id").asLong());
    }

    @Then("the response id matches the stored {string}")
    public void theResponseIdMatchesStored(String key) throws IOException {
        assertThat(responseJson().path("id").asLong()).isEqualTo(scenarioContext.get(key, Long.class));
    }

    @Then("the response contains field {string} with value {string}")
    public void responseContainsFieldWithValue(String fieldName, String expectedValue) throws IOException {
        assertThat(responseJson().path(fieldName).asText()).as("Field '%s'", fieldName).isEqualTo(expectedValue);
    }
}
