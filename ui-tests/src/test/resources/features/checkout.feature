@ui @regression
Feature: Checkout

  @smoke
  Scenario: Complete a purchase with random customer info
    Given I have an item in the cart
    When I complete the checkout
    Then I should see a confirmation message

  @negative
  Scenario: Checkout fails when first name is missing
    Given I have an item in the cart
    When I proceed to checkout with first name "" last name "Doe" and postal code "12345"
    Then I should see a checkout error message

  @negative
  Scenario: Checkout fails when last name is missing
    Given I have an item in the cart
    When I proceed to checkout with first name "John" last name "" and postal code "12345"
    Then I should see a checkout error message

  @negative
  Scenario: Checkout fails when postal code is missing
    Given I have an item in the cart
    When I proceed to checkout with first name "John" last name "Doe" and postal code ""
    Then I should see a checkout error message
