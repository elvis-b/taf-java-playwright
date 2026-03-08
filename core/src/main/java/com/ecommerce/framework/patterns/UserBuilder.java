package com.ecommerce.framework.patterns;
import com.ecommerce.framework.models.User;

/**
 * Fluent builder for {@link User} instances used in tests.
 */
public class UserBuilder {

    private final User user = new User();

    private UserBuilder() {
    }

    public static UserBuilder aUser() {
        return new UserBuilder();
    }

    public UserBuilder withUsername(String username) {
        user.setUsername(username);
        return this;
    }

    public UserBuilder withFullName(String fullName) {
        user.setFullName(fullName);
        return this;
    }

    public UserBuilder withEmail(String email) {
        user.setEmail(email);
        return this;
    }

    public UserBuilder withPassword(String password) {
        user.setPassword(password);
        return this;
    }

    public User build() {
        return user;
    }

}
