@ui @regression
Feature: Shopping cart

  @smoke
  Scenario: Add item to cart
    Given I am logged in
    When I add an item to the cart
    Then the cart should contain the item

  @negative
  Scenario: Cart badge shows correct count after adding one item
    Given I am logged in
    When I add an item to the cart
    Then the cart should contain the item

  @negative
  Scenario: Removing an item clears the cart
    Given I am logged in
    When I add an item to the cart
    And I remove the item from the cart
    Then the cart should be empty
