package com.ecommerce.api.steps;

import com.ecommerce.api.clients.AuthService;
import com.ecommerce.api.config.ApiClientFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class AuthSteps {

    @Autowired
    private AuthService authService;

    @Autowired
    private ApiClientFactory apiClientFactory;

    private String token;

    /**
     * Executes an authentication request using the API.
     *
     * @throws IOException when the API call fails
     */
    @When("I authenticate via the API")
    public void iAuthenticateViaTheApi() throws IOException {
        Map<String, Object> body = new HashMap<>();
        body.put("username", "mor_2314");
        body.put("password", "83r5^_");

        Call<Map<String, Object>> call = authService.login(body);
        Response<Map<String, Object>> response = call.execute();
        assertThat(response.isSuccessful()).isTrue();

        Map<String, Object> payload = response.body();
        assertThat(payload).isNotNull();

        token = String.valueOf(payload.get("token"));
        apiClientFactory.setToken(token);
    }

    /**
     * Asserts that a token value was returned by the API.
     */
    @Then("I receive a valid token")
    public void iReceiveAValidToken() {
        assertThat(token).isNotBlank();
    }
}

