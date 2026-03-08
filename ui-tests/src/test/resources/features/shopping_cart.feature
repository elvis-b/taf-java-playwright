Feature: Shopping cart
  Scenario: Add item to cart
    Given I am logged in
    When I add an item to the cart
    Then the cart should contain the item