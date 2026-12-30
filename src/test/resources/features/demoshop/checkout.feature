# https://qapractice.hakdogan.com/demo-shop/checkout/

Feature: Demo Shop - Checkout

  Background:
    Given the customer is signed in
    And the shop is open

  # Positive: a customer can buy a product. The mug costs $11.50 and shipping costs $4.95
  @smoke
  Scenario: Customer can buy a product
    When the customer adds "Steel mug" to the cart
    And the customer goes to the checkout
    And the customer orders with the postcode "12345"
    Then the order number is "WF-1013"
    And the order total is "$16.45"

  # Negative: a customer cannot order with a wrong postcode
  @negative
  Scenario: Customer cannot order with a wrong postcode
    When the customer adds "Steel mug" to the cart
    And the customer goes to the checkout
    And the customer orders with the postcode "123"
    Then the postcode error is "Enter a postcode with 5 digits."
    And the customer is still on the Checkout page
