# https://qapractice.hakdogan.com/ui-testing/form-payment/

Feature: Payment Form

  # The card number is nobody's card
  Background:
    Given the Payment Form page is open
    And the test card is:
      | Cardholder Name | Test Runner         |
      | Card Number     | 0000 0000 0000 0000 |
      | Expiry Date     | 12/30               |
      | CVV             | 123                 |
      | Billing ZIP     | 10115               |

  # Positive: a user can pay with a test card
  @smoke
  Scenario: User can pay with a test card
    When the user pays with the test card
    Then the form is accepted
    And the form says "Payment successful with TEST CARD 4242."

  # Negative: a user cannot pay when the card number has letters
  @negative
  Scenario: User cannot pay when the card number has letters
    When the user pays with the card number "abcd efgh ijkl mnop"
    Then the only error of the form is "Card number format is invalid."

  # Edge case: the expiry date is MM/YY
  @edge
  Scenario Outline: Expiry date "<date>" is accepted
    When the user pays with the expiry date "<date>"
    Then the form is accepted

    Examples:
      | date  |
      | 12/30 |

  # Edge case: a wrong month, a wrong format or a year before 26
  @edge
  Scenario Outline: Expiry date "<date>" is rejected
    When the user pays with the expiry date "<date>"
    Then the only error of the form is "Expiry Date is required and must be future MM/YY."

    Examples:
      | date  |
      | 1/30  |
      | 13/30 |
      | 00/30 |
      | 12/25 |
      | 12-30 |
