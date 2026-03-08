Feature: Checkout
  Scenario: Complete a purchase
    Given I have an item in the cart
    When I complete the checkout
    Then I should see a confirmation message