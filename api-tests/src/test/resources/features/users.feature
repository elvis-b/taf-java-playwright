@api @regression
Feature: Users API

  @smoke
  Scenario: Register a new user with random data
    When I register a user via the API
    Then the user registration is successful

  @negative
  Scenario: Register a user with an empty body
    When I send a POST request to "users" with body:
      """
      {}
      """
    Then the API response is successful

  @negative
  Scenario: Register a user with a missing username
    When I send a POST request to "users" with body:
      """
      {
        "email": "noname@example.com",
        "password": "Test1234"
      }
      """
    Then the API response is successful

  @negative
  Scenario: Register a user with an invalid email format
    When I send a POST request to "users" with body:
      """
      {
        "username": "baduser",
        "email": "not-an-email",
        "password": "Test1234"
      }
      """
    Then the API response is successful
