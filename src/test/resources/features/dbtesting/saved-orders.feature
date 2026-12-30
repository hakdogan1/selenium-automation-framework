# https://qapractice.hakdogan.com/db-testing/

@db @local
Feature: DB - Saved Orders

  # Positive: one order makes the right rows in the tables
  @smoke
  Scenario: An order is saved with its product and payment
    When the user orders 2 pieces of "QA-COURSE-02"
    Then the API answers with the status 201
    And the database has exactly this order:
      | status  | total  | sku          | quantity | unit_price | amount | method | payment    |
      | created | 218.00 | QA-COURSE-02 | 2        | 109.00     | 218.00 | visa   | authorized |

  # Positive: an order takes pieces from the stock, and a cancel brings them back
  @regression
  Scenario: An order lowers the stock and a cancel brings it back
    Given the test knows the stock of "QA-COURSE-03" in the database
    When the user orders 4 pieces of "QA-COURSE-03"
    Then the API answers with the status 201
    And the database has 4 pieces of "QA-COURSE-03" less than before
    When the user cancels the order
    Then the API answers with the status 200
    And the database has the same stock of "QA-COURSE-03" as before

  # Negative: the second product is not in stock, so no half order stays in the database
  @negative
  Scenario: A refused order leaves nothing in the database
    Given the test knows the orders of customer 1010 and the stock of "DB-03"
    When customer 1010 orders 1 piece of "DB-03" and 10 pieces of "BK-07"
    Then the API answers with the status 409
    And customer 1010 has the same orders and the stock of "DB-03" is the same
