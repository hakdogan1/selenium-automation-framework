# https://qapractice.hakdogan.com/demo-shop/orders/

Feature: Demo Shop - Orders

  Background:
    Given the customer is signed in
    And the Orders page is open

  # Positive: a customer can filter the orders by status
  @regression
  Scenario: Customer can filter the cancelled orders
    When the customer chooses the status "Cancelled"
    Then the orders are "WF-1008, WF-1004, WF-1002"

  # Negative: a customer cannot find an order that does not exist
  @negative
  Scenario: Customer cannot find an order that does not exist
    When the customer searches for "Canoe"
    Then the message "No orders found." is shown
    And the list of orders is empty
