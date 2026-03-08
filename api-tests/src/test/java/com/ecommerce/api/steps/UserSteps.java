package com.ecommerce.api.steps;

import com.ecommerce.api.stories.UserStory;
import com.ecommerce.framework.models.User;
import com.ecommerce.framework.patterns.UserBuilder;
import com.ecommerce.framework.testdata.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

public class UserSteps {

    @Autowired
    private UserStory userStory;

    private final TestContext context = new TestContext();
    private User createdUser;

    @When("I register a user via the API")
    public void iRegisterAUserViaTheApi() throws Exception {
        User request = UserBuilder.aUser()
                .withUsername("api_user")
                .withFullName("API User")
                .withEmail("api.user@example.com")
                .withPassword("secret")
                .build();
        createdUser = userStory.registerUser(request, context);
    }

    /**
     * Asserts that the user registration succeeded.
     */
    @Then("the user registration is successful")
    public void theUserRegistrationIsSuccessful() {
        assertThat(createdUser).isNotNull();
        assertThat(createdUser.getId()).isNotNull();
    }
}
