Feature: API Contract and Negative Testing

  #POST with headers
  Scenario: Create product with custom headers
    Given I set request header "X-Client-Version" to "1.0.0"
    And I set request header "X-Request-ID" to "test-123"
    When I send a POST request to "products" with body:
      """
      {
        "title": "Premium Widget",
        "price": 99.99,
        "category": "Electronics"
      }
      """
    Then the API response status is 201
    And the response body contains a valid id
    And I store the response id as "createdProductId"

  #POST with query parameters
  Scenario: Create user with query parameters
    Given I set query parameter "sendEmail" to "true"
    And I set query parameter "source" to "api-test"
    When I send a POST request to "users" with body:
      """
      {
        "username": "testuser",
        "email": "test@example.com",
        "fullName": "Test",
        "password": "password123"
      }
      """
    Then the API response is successful
    And the response body contains a valid id

  #POST with both headers AND query parameters
  Scenario: Create product with headers and query params
    Given I set the following request headers:
      | Content-Type     | application/json |
      | X-API-Key        | test-key-123     |
      | X-Correlation-ID | corr-456         |
    And I set the following query parameters:
      | skipValidation | false  |
      | notify         | true   |
    When I send a POST request to "products" with body:
      """
      {
        "title": "Test Product",
        "price": 29.99
      }
      """
    Then the API response status is 201

  #GET with query parameters (filtering/pagination)
  Scenario: Retrieve products with query filters
    Given I set query parameter "category" to "Electronics"
    And I set query parameter "maxPrice" to "100"
    And I set query parameter "page" to "1"
    And I set query parameter "limit" to "10"
    When I send a GET request to "products"
    Then the API response is successful

  #GET by ID with custom headers
  Scenario: Get product by ID with auth header
    Given I set request header "Authorization" to "Bearer fake-token"
    When I send a GET request to "products" with id "123"
    Then the API response status is 200

  #PUT with headers and body
  Scenario: Update product with custom headers
    Given I set request header "X-User-ID" to "admin-001"
    When I send a PUT request to "products" with id "123" and body:
      """
      {
        "title": "Updated Product Name",
        "price": 149.99
      }
      """
    Then the API response is successful

  #DELETE with headers
  Scenario: Delete product with admin header
    Given I set request header "X-Admin-Token" to "secret"
    When I send a DELETE request to "products" with id "456"
    Then the API response status is 204
    And the response body is empty

  #Negative test - invalid endpoint
  Scenario: Send request to non-existent endpoint
    When I send a POST request to "invalid-endpoint" with body:
      """
      {"test": "data"}
      """
    Then the API response is not successful
    And the API response status is 404

  #Negative test - missing required header
  Scenario: Create product without required headers
    Given I clear all request headers
    When I send a POST request to "products" with body:
      """
      {"title": "Test"}
      """
    Then the API response is successful

  #Contract test - verify response field values
  Scenario: Verify product response contains expected fields
    When I send a POST request to "products" with body:
      """
      {
        "title": "Contract Test Product",
        "price": 49.99,
        "category": "Testing"
      }
      """
    Then the API response is successful
    And the response contains field "title" with value "Contract Test Product"
    And the response contains field "category" with value "Testing"

  #Chain requests - create then retrieve
  Scenario: Create product and retrieve it by ID
    When I send a POST request to "products" with body:
      """
      {"title": "Chained Product", "price": 99.99}
      """
    Then the API response status is 201
    And I store the response id as "productId"
    When I send a GET request to "products" with id "{productId}"
    Then the API response is successful
    And the response contains field "title" with value "Chained Product"

  #Multiple headers and parameters together
  Scenario: Full request customization
    Given I set the following request headers:
      | X-Client-ID      | mobile-app-v2  |
      | X-Request-ID     | req-789        |
      | Accept-Language  | en-US          |
    And I set the following query parameters:
      | includeMetadata  | true           |
      | enrichResponse   | true           |
    When I send a POST request to "products" with body:
      """
      {
        "title": "Fully Configured Product",
        "price": 199.99,
        "description": "Featured new product"
      }
      """
    Then the API response is successful
    And the response body contains a valid id

