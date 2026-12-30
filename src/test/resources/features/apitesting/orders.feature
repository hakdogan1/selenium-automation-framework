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
