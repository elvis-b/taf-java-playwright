Feature: Login to SauceDemo
  Scenario: Successful login
    When I log in with valid credentials
    Then I should see the inventory page