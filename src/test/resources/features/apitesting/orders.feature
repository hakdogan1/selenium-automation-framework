# https://qapractice.hakdogan.com/api-testing/

@api @local
Feature: API - Orders

  # Positive: the order has the right price and payment, and it is saved
  @smoke
  Scenario: User can create an order
    When the user orders 2 pieces of "DB-02"
    Then the API answers with the status 201
    And the answer has all fields of an order
    And the order has 2 pieces of "DB-02" for 69.00 each
    And the total and the payment are 138.00
    And the same order is saved

  # Negative: a user cannot order more pieces than the shop has
  @negative
  Scenario: User cannot order more than the stock
    Given the shop has less than 10 pieces of "BK-07"
    When the user orders 10 pieces of "BK-07"
    Then the API answers with the status 409
    And the error is "conflict"
    And the answer says how many pieces the shop has
    And the shop has the same number of "BK-07" as before

  # Positive: after a cancel the money goes back and the stock is the same as before
  @regression
  Scenario: User can cancel an order
    Given the test knows the stock of "UI-01"
    When the user orders 3 pieces of "UI-01"
    Then the API answers with the status 201
    And the shop has 3 pieces of "UI-01" less than before
    When the user cancels the order
    Then the API answers with the status 200
    And the API shows the order as "cancelled" and the payment as "refunded"
    And the shop has the same number of "UI-01" as before

  # Positive: a customer gets a list without the orders of other people
  @regression
  Scenario: Customer sees only their own orders
    Given the API user is signed in
    When the user asks for their orders
    Then the API answers with the status 200
    And the answer has all fields of an order list
    And every order belongs to the user
    And the admin sees the same orders of this user

  # Negative: the API does not even say that the order exists
  @negative
  Scenario: Customer cannot open the order of another user
    Given the API user is signed in
    When the user opens the order "ord-7001"
    Then the API answers with the status 404
    And the error is "not_found"
    And the error message is "Order was not found"
    And the admin can open the order "ord-7001"

  # Positive: paid, shipped, delivered
  @regression
  Scenario: Admin can deliver an order
    When the user orders 1 piece of "DK-05"
    Then the API answers with the status 201
    When the admin changes the order to "paid"
    Then the API answers with the status 200
    And the answer shows the order as "paid"
    When the admin changes the order to "shipped"
    Then the API answers with the status 200
    And the answer shows the order as "shipped"
    When the admin changes the order to "delivered"
    Then the API answers with the status 200
    And the answer has all fields of an order
    And the API shows the order as "delivered" and the payment as "captured"

  # Negative: an order that is not paid cannot be shipped
  @negative
  Scenario: An order cannot skip a step
    When the user orders 1 piece of "ST-07"
    Then the API answers with the status 201
    When the admin changes the order to "shipped"
    Then the API answers with the status 409
    And the error is "conflict"
    And the error message is "An order cannot go from created to shipped"
    And the API shows the order as "created" and the payment as "authorized"
