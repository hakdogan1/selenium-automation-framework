# https://qapractice.hakdogan.com/ui-testing/form-checkout/

Feature: Checkout Form

  Background:
    Given the Checkout Form page is open
    And the order is:
      | Customer Email   | qa.checkout@example.test |
      | Full Name        | Test Runner              |
      | Shipping Address | Teststrasse 1            |
      | City             | Berlin                   |
      | Payment Method   | test-success             |
      | Review Order     | yes                      |
      | Accept Terms     | yes                      |

  # Positive: a user can order
  @smoke
  Scenario: User can order
    When the user submits the order
    Then the form is accepted
    And the form says "Order submitted successfully. Confirmation VL-2042 is ready."

  # Negative: a user cannot order when the payment is declined
  @negative
  Scenario: User cannot order when the payment is declined
    When the user submits the order with the payment method "test-declined"
    Then the only error of the form is "Declined payment blocks checkout."
