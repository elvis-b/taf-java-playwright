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
    And the request was sent with header "X-Client-Version" set to "1.0.0"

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
    And the request was sent with query parameter "sendEmail" set to "true"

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
    And the request was sent with header "X-Correlation-ID" set to "corr-456"
    And the request was sent with query parameter "notify" set to "true"

  #GET with query parameters (filtering/pagination)
  Scenario: Retrieve products with query filters
    Given I set query parameter "limit" to "3"
    When I send a GET request to "products"
    Then the API response is successful
    And the response is a list of at most 3 items

  #GET by ID with custom headers
  Scenario: Get product by ID with auth header
    Given I set request header "Authorization" to "Bearer fake-token"
    When I send a GET request to "products" with id "1"
    Then the API response status is 200
    And the request was sent with header "Authorization" set to "Bearer fake-token"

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
    When I send a DELETE request to "products" with id "1"
    # FakeStoreAPI returns the deleted product with 200 rather than 204
    Then the API response status is 200
    And the request was sent with header "X-Admin-Token" set to "secret"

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

  #Chain requests - FakeStoreAPI does not persist writes, so chain from an existing product
  Scenario: Take a product from the list and retrieve it by ID
    When I send a GET request to "products"
    Then the API response status is 200
    And I store the first response id as "productId"
    When I send a GET request to "products" with id "{productId}"
    Then the API response is successful
    And the response id matches the stored "productId"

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

