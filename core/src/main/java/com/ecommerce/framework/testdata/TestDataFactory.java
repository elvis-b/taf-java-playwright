package com.ecommerce.framework.testdata;

import com.ecommerce.framework.models.Product;
import com.ecommerce.framework.models.User;
import com.ecommerce.framework.patterns.ProductBuilder;
import com.ecommerce.framework.patterns.UserBuilder;
import net.datafaker.Faker;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Generates test data using JavaFaker.
 * <p>
 * Provides random values, named presets, and helpers so step definitions
 * never need hard-coded strings. Example:
 * {@code testDataFactory.randomUser()}, {@code testDataFactory.premiumProduct()}, {@code testDataFactory.randomPostalCode()}
 */
public class TestDataFactory {

    // ThreadLocal so parallel Cucumber scenarios each get their own Faker instance
    private static final ThreadLocal<Faker> FAKER =
            ThreadLocal.withInitial(() -> new Faker(Locale.US));

    private static Faker faker() {
        return FAKER.get();
    }

    // ──────────────────────────────────────────────────────────────
    // USER GENERATION
    // ──────────────────────────────────────────────────────────────

    /** Fully random user – unique on every call. */
    public User randomUser() {
        String username = faker().internet().username().toLowerCase()
                + ThreadLocalRandom.current().nextInt(1000, 9999);
        return UserBuilder.aUser()
                .withUsername(username)
                .withEmail(username + "@testmail.com")
                .withFullName(faker().name().fullName())
                .withPassword(faker().internet().password(8, 16))
                .build();
    }

    /** Random user whose e-mail belongs to the supplied domain. */
    public User randomUserWithDomain(String domain) {
        String username = faker().internet().username().toLowerCase()
                + ThreadLocalRandom.current().nextInt(1000, 9999);
        return UserBuilder.aUser()
                .withUsername(username)
                .withEmail(username + "@" + domain)
                .withFullName(faker().name().fullName())
                .withPassword(faker().internet().password(8, 16))
                .build();
    }

    // ──────────────────────────────────────────────────────────────
    // PRODUCT GENERATION
    // ──────────────────────────────────────────────────────────────

    /** Fully random product with a price between $5 and $500. */
    public Product randomProduct() {
        return ProductBuilder.aProduct()
                .withTitle(faker().commerce().productName())
                .withDescription(faker().lorem().sentence())
                .withPrice(randomPrice(5.0, 500.0))
                .withCategory(faker().commerce().department())
                .build();
    }

    /** Premium product – price $500–$2000, category "Electronics". */
    public Product premiumProduct() {
        return ProductBuilder.aProduct()
                .withTitle("Premium " + faker().commerce().productName())
                .withDescription("Top-tier quality: " + faker().lorem().sentence())
                .withPrice(randomPrice(500.0, 2000.0))
                .withCategory("Electronics")
                .build();
    }

    /** Budget product – price $1–$20, category "Clothing". */
    public Product budgetProduct() {
        return ProductBuilder.aProduct()
                .withTitle("Value " + faker().commerce().productName())
                .withDescription("Great value: " + faker().lorem().sentence())
                .withPrice(randomPrice(1.0, 20.0))
                .withCategory("Clothing")
                .build();
    }

    /** Product missing a required title — useful for negative/contract tests. */
    public Product invalidProduct() {
        return ProductBuilder.aProduct()
                .withDescription(faker().lorem().sentence())
                .withPrice(randomPrice(10.0, 50.0))
                .withCategory(faker().commerce().department())
                .build();  // no title
    }

    /** Random product pinned to a specific category. */
    public Product randomProductInCategory(String category) {
        return ProductBuilder.aProduct()
                .withTitle(faker().commerce().productName())
                .withDescription(faker().lorem().sentence())
                .withPrice(randomPrice(5.0, 500.0))
                .withCategory(category)
                .build();
    }

    // ──────────────────────────────────────────────────────────────
    // CHECKOUT / FORM DATA
    // ──────────────────────────────────────────────────────────────

    public String randomFirstName() {
        return faker().name().firstName();
    }

    public String randomLastName() {
        return faker().name().lastName();
    }

    public String randomPostalCode() {
        return faker().address().zipCode();
    }

    // ──────────────────────────────────────────────────────────────
    // PRIMITIVES
    // ──────────────────────────────────────────────────────────────

    public String randomEmail() {
        return faker().internet().emailAddress();
    }

    public String randomUsername() {
        return faker().internet().username().toLowerCase()
                + ThreadLocalRandom.current().nextInt(100, 999);
    }

    public String randomPassword() {
        return faker().internet().password(8, 16);
    }

    public String randomPhoneNumber() {
        return faker().phoneNumber().phoneNumber();
    }

    public BigDecimal randomPrice(double min, double max) {
        double raw = ThreadLocalRandom.current().nextDouble(min, max);
        return BigDecimal.valueOf(raw).setScale(2, RoundingMode.HALF_UP);
    }
}

