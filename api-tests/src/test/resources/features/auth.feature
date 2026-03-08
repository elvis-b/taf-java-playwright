Feature: Authentication API
  Scenario: Login with valid credentials
    When I authenticate via the API
    Then I receive a valid token