Feature: Products API
  Scenario: Create and verify a product
    When I create a product via the API
    Then the product can be retrieved via the API