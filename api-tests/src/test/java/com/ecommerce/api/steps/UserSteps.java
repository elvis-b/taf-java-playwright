package com.ecommerce.api.steps;

import com.ecommerce.api.stories.UserStory;
import com.ecommerce.framework.models.User;
import com.ecommerce.framework.testdata.ScenarioContext;
import com.ecommerce.framework.testdata.TestContext;
import com.ecommerce.framework.testdata.TestDataFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

public class UserSteps {

    @Autowired
    private UserStory userStory;

    @Autowired
    private TestDataFactory testDataFactory;

    @Autowired
    private ScenarioContext scenarioContext;

    @Autowired
    private TestContext context;

    @When("I register a user via the API")
    public void iRegisterAUserViaTheApi() throws Exception {
        User createdUser = userStory.registerUser(testDataFactory.randomUser(), context);
        scenarioContext.set("createdUser", createdUser);
    }

    @Then("the user registration is successful")
    public void theUserRegistrationIsSuccessful() {
        User createdUser = scenarioContext.get("createdUser", User.class);
        assertThat(createdUser).isNotNull();
        assertThat(createdUser.getId()).isNotNull();
    }
}
