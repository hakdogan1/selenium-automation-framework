# https://qapractice.hakdogan.com/demo-shop/cart/

Feature: Demo Shop - Cart

  Background:
    Given the shop is open

  # Positive: a customer can add two products and see the right price
  @regression
  Scenario: Customer can add two products
    When the customer adds "Steel mug" to the cart
    And the customer adds "Wool socks" in size "M" to the cart
    And the customer opens the cart
    Then the cart has "Steel mug, Wool socks"
    And the subtotal is "$19.15"

  # Negative: a customer cannot use a wrong promo code
  @negative
  Scenario: Customer cannot use a wrong promo code
    When the customer adds "Steel mug" to the cart
    And the customer opens the cart
    And the customer uses the promo code "SAVE10"
    Then the promo code message is "This code is not valid."
