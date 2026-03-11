@api @smoke @regression
Feature: Authentication API

  @smoke
  Scenario: Login with valid credentials
    When I authenticate via the API
    Then I receive a valid token

  @negative
  Scenario: Login with an empty body returns a response
    When I send a POST request to "users" with body:
      """
      {}
      """
    Then the API response is successful

  @negative
  Scenario: Login with a missing password
    When I send a POST request to "users" with body:
      """
      {
        "username": "some_user"
      }
      """
    Then the API response is successful

  @negative
  Scenario: Login with blank credentials
    When I send a POST request to "users" with body:
      """
      {
        "username": "",
        "password": ""
      }
      """
    Then the API response is successful
