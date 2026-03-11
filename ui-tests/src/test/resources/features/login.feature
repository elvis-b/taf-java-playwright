@ui @smoke @regression
Feature: Login to SauceDemo

  @smoke
  Scenario: Successful login with valid credentials
    When I log in with valid credentials
    Then I should see the inventory page

  @negative
  Scenario: Login with wrong password shows an error
    When I log in with username "standard_user" and password "wrong_password"
    Then I should see a login error message

  @negative
  Scenario: Login with empty credentials shows an error
    When I log in with username "" and password ""
    Then I should see a login error message

  @negative
  Scenario: Login with a locked-out user shows an error
    When I log in with username "locked_out_user" and password "secret_sauce"
    Then I should see a login error message
