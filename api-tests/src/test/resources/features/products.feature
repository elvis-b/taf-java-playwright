@api @regression
Feature: Products API

  @smoke
  Scenario: Create and verify a product with random data
    When I create a product via the API
    Then the product can be retrieved via the API

  @regression
  Scenario: Create a product with specific details
    When I create a product with the following details:
      | title       | Premium Wireless Headphones |
      | description | Noise-cancelling, 30h battery |
      | price       | 199.99                        |
      | category    | Electronics                   |
    Then the product is created with title "Premium Wireless Headphones"

  @negative
  Scenario: Create a product with missing title returns a response
    When I send a POST request to "products" with body:
      """
      {
        "description": "No title provided",
        "price": 9.99,
        "category": "Books"
      }
      """
    Then the API response is successful

  @negative
  Scenario: Create a product with a negative price
    When I send a POST request to "products" with body:
      """
      {
        "title": "Bad Price Item",
        "description": "Negative price test",
        "price": -5.00,
        "category": "Clothing"
      }
      """
    Then the API response is successful

  @negative
  Scenario: Create a product with an empty body
    When I send a POST request to "products" with body:
      """
      {}
      """
    Then the API response is successful
