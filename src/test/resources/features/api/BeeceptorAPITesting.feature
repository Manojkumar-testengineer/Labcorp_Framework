@API
Feature: API Testing for Beeceptor Echo Service

  Scenario: Test GET Request with Response Validation
    Given User sends a GET request
    Then User validates that response contains "path" field
    And User validates that response contains "ip" field
    And User validates that all response headers are present
    And User validates that response status code is 200

  Scenario: Test POST Request with Order Data
    Given User prepares POST request with order payload
    When User sends POST request
    Then User validates that response status code is 200
    And User validates customer name is "Jane Smith"
    And User validates customer email is "janesmith@example.com"
    And User validates customer phone is "1-987-654-3210"
    And User validates customer address city is "Metropolis"
    And User validates first product name is "Wireless Headphones"
    And User validates first product price is 79.99
    And User validates second product name is "Smartphone Case"
    And User validates second product quantity is 2
    And User validates payment method is "credit_card"
    And User validates payment amount is 111.97
    And User validates payment currency is "USD"
    And User validates shipping method is "standard"
    And User validates order status is "processing"

