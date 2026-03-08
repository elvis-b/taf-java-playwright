Feature: Users API
  Scenario: Register a new user
    When I register a user via the API
    Then the user registration is successful