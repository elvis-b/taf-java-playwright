# E-Commerce Test Automation Framework - Java | Spring Boot | Playwright | Cucumber

[![Tests](https://github.com/elvis-b/taf-java-playwright/actions/workflows/tests.yml/badge.svg)](https://github.com/elvis-b/taf-java-playwright/actions/workflows/tests.yml)
[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Playwright](https://img.shields.io/badge/Playwright-1.44.0-45ba4b.svg)](https://playwright.dev/)
[![Cucumber](https://img.shields.io/badge/Cucumber-7.18.1-23d96c.svg)](https://cucumber.io/)

> **Production-ready test automation framework** covering API and UI layers with Spring Boot, Cucumber BDD, Playwright, and Retrofit. Features enterprise design patterns, CI/CD integration, and comprehensive Allure reporting.

📖 **[Read the Full Technical Article](https://www.elvisbucatariu.com/blog/ecommerce-test-automation-framework)** - Deep dive into architecture, design patterns, and implementation details.

---

## What's Inside

| Layer | Tech | Purpose |
|---|---|---|
| API Tests | Retrofit + OkHttp + Cucumber | BDD-style REST API automation |
| UI Tests | Playwright (Java) + Cucumber | End-to-end browser automation |
| Core | Spring Boot + DataFaker | Shared models, config, test data, utilities |
| Reporting | Allure + Cucumber HTML | Aggregated test reports |
| CI/CD | GitHub Actions, Jenkins + Docker | API and UI suites on every pull request; containerised Jenkins pipeline |

---


## ⚡ Quick Start

```bash
# Clone the repository
git clone https://github.com/elvis-b/taf-java-playwright.git
cd taf-java-playwright

# Run all tests
mvn clean test

# Run specific test suites
mvn -pl api-tests -am test          # API tests only
mvn -pl ui-tests -am test           # UI tests only

# Run against specific environment
mvn test -Dspring.profiles.active=qa

# Start CI/CD infrastructure
docker-compose up -d                 # Jenkins on :8080, Allure on :5050
```

---


## Project Structure

```
taf-java-playwright/
├── core/               # Shared framework: models, builders, config, test data utils
├── api-tests/          # API test module: Retrofit clients, step definitions, feature files
├── ui-tests/           # UI test module: Playwright pages, step definitions, feature files
├── reporting/          # Allure reporting integration
├── Jenkinsfile         # CI pipeline definition
└── docker-compose.yml  # Jenkins + Allure containers
```

---

## Architecture & Design Patterns

### Core Module
The `core` module is the backbone — everything shared lives here so no module duplicates it:

- **Builder Pattern** — `UserBuilder` / `ProductBuilder` create domain objects fluently, keeping test data setup readable.
- **Observer Pattern** — `TestDataObserver` interface with `ApiCleanupObserver` and `DbCleanupObserver` implementations. After each scenario, registered observers auto-clean created data — no manual teardown in step definitions.
- **Factory + Spring DI** — `TestDataFactory` centralises fake data generation (via DataFaker). `TestDataManager` manages lifecycle. Both are Spring-managed beans injected wherever needed.
- **ScenarioContext / TestContext** — a thread-safe context object passed between step definition classes via Spring's DI, replacing fragile static variables.

### API Tests Module
- **Retrofit service interfaces** (`UserService`, `ProductService`, `CartService`, `AuthService`) define the API contract cleanly — adding a new endpoint means adding one method.
- **OkHttp Interceptors** — `AuthInterceptor`, `LoggingInterceptor`, `CorrelationInterceptor`, and `RetryInterceptor` are stacked on the HTTP client. Cross-cutting concerns (auth tokens, request IDs, retry logic) are handled in one place, not scattered across tests.
- **Story classes** (`UserStory`, `ProductStory`, `CartStory`) sit between step definitions and Retrofit clients, keeping steps thin and business-readable.
- **Spring Boot test context** (`CucumberSpringConfiguration`) wires everything with `@SpringBootTest` — beans are injected, profiles are respected, no manual wiring.

### UI Tests Module
- **Page Object Model** — each page/component (`LoginPage`, `InventoryPage`, `CartPage`, `CheckoutPage`, `HeaderComponent`) encapsulates its locators and actions. Tests never touch raw selectors.
- **BasePage** — shared Playwright setup (waits, navigation helpers) inherited by all pages.
- **Playwright config** is Spring-managed — `Browser`, `BrowserContext`, and `Page` are created once per scenario via `@Scope("cucumber-glue")`, then torn down by `CucumberHooks`.

---

## BDD with Cucumber + Spring

Feature files are written in plain English (`features/users.feature`, `features/products.feature`, `features/login.feature`, etc.) and owned by the whole team — developers, testers, and product managers can read them.

Spring's dependency injection flows naturally into Cucumber step definitions. Every step class is a Spring component, which means:
- No `new` keyword for clients or helpers.
- `application.yml` drives environment config — switch environments with a Maven profile flag.
- `@Value` / `@ConfigurationProperties` bind config cleanly to typed POJOs (`ApiProperties`, `UiProperties`).

---


## 🎨 Design Patterns

### 1. Observer Pattern - Automatic Cleanup

```java
// No manual cleanup needed - observers handle it automatically
@After
public void cleanup() {
    testDataManager.notifyObservers(); // All test data deleted
}
```

### 2. Builder Pattern - Readable Test Data

```java
// Only specify what matters for your test
User user = UserBuilder.aUser()
    .withEmail("test@example.com")
    .withRole(ADMIN)
    .build(); // Other fields auto-generated
```

### 3. Spring DI

```java
// No 'new' keyword, no static variables - fully testable
@Autowired private UserService userService;
@Autowired private PlaywrightPage page;
@Autowired private TestContext context;
```

### Other Patterns
- **Factory Pattern** - Centralized client and object creation
- **Page Object Model** - Maintainable, encapsulated UI logic
- **Strategy Pattern** - Configurable test execution strategies

## CI/CD: GitHub Actions and Jenkins + Docker

GitHub Actions runs the API and UI suites in parallel on every pull request, on pushes to `main` and once a week, and keeps the Cucumber and Allure results as artifacts. Jenkins runs the same suites in containers:

The whole pipeline runs in Docker — no local setup needed on a CI agent.

```bash
docker-compose up -d   # starts Jenkins on :8080 and Allure on :5050
```

**Jenkins pipeline stages (`Jenkinsfile`):**
1. **Checkout** — pulls source, logs the commit SHA.
2. **Build** — `mvn clean install -DskipTests` compiles all modules.
3. **API Tests** — `mvn -pl api-tests -am test` runs only the API suite.
4. **UI Tests** — `mvn -pl ui-tests -am test -Dspring.profiles.active=qa` runs the UI suite against QA.
5. **Reports** — JUnit XML results are published; Allure results are archived.

Allure runs as a sidecar container watching the results folder — reports update live as tests finish.

---

## Running Locally

```bash
# Full suite
mvn clean test

# API tests only
mvn -pl api-tests -am test

# UI tests only
mvn -pl ui-tests -am test

# Against a specific environment
mvn -pl api-tests -am test -Dspring.profiles.active=qa
```

Environment config lives in:
- `core/src/main/resources/application.yml` (default)
- `core/src/main/resources/application-dev.yml`
- `core/src/main/resources/application-qa.yml`

---

## Scalability — How to Extend the Framework

### Adding a new API / microservice
1. Create a Retrofit interface in `api-tests/src/main/java/.../clients/` (e.g. `OrderService.java`).
2. Register it as a bean in `ApiClientFactory`.
3. Add a Story class (e.g. `OrderStory.java`) to hold business-level methods.
4. Write step definitions and a `.feature` file — done. No changes to `core` or infrastructure needed.

### Adding a new UI flow
1. Create a Page Object in `ui-tests/.../pages/`.
2. Add step definitions and a `.feature` file.
3. The Playwright `Page` instance is already injected by Spring — just use it.

### Migrating test data storage to MongoDB (or any DB)
- Add a `MongoDbCleanupObserver` implementing `TestDataObserver` and register it as a Spring bean.
- The observer pattern means existing observers (API, H2) are untouched — open/closed principle in action.

### Running in parallel
`maven-surefire-plugin` is configured with `forkCount=3`. Scaling up is a one-line change in the root `pom.xml`.

---

## Key Technology Versions

| Library | Version |
|---|---|
| Java | 21 |
| Spring Boot | 3.2.5 |
| Cucumber | 7.18.1 |
| Playwright | 1.44.0 |
| Retrofit | 2.11.0 |
| OkHttp | 4.12.0 |
| Allure | 2.32.0 |
| JUnit Jupiter | 5.10.2 |