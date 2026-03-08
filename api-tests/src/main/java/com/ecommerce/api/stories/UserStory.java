package com.ecommerce.api.stories;

import com.ecommerce.api.clients.UserService;
import com.ecommerce.framework.models.User;
import com.ecommerce.framework.testdata.ApiCleanupObserver;
import com.ecommerce.framework.testdata.TestDataManager;
import com.ecommerce.framework.testdata.TestContext;
import org.springframework.stereotype.Component;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;

@Component
public class UserStory {

    private final UserService userService;
    private final TestDataManager testDataManager;
    private final ApiCleanupObserver apiCleanupObserver;

    public UserStory(UserService userService, TestDataManager testDataManager, ApiCleanupObserver apiCleanupObserver) {
        this.userService = userService;
        this.testDataManager = testDataManager;
        this.apiCleanupObserver = apiCleanupObserver;
        this.testDataManager.registerObserver(apiCleanupObserver);
    }

    public User registerUser(User request, TestContext context) throws IOException {
        Call<User> createCall = userService.createUser(request);
        Response<User> response = createCall.execute();
        if (!response.isSuccessful() || response.body() == null) {
            throw new RuntimeException("Failed to register user: " + response.code() + " - " + response.message());
        }
        User created = response.body();

        apiCleanupObserver.registerCleanupAction(() -> {
            // Placeholder for delete user when API supports it.
        });

        return created;
    }
}
