# https://qapractice.hakdogan.com/ui-testing/form-address/

Feature: Address Form

  Background:
    Given the Address Form page is open
    And the address is:
      | Address Line 1 | Teststrasse 1 |
      | City           | Berlin        |
      | State          | Berlin        |
      | Postal Code    | 10115         |
      | Country        | DE            |
      | Phone Number   | 0301234567    |

  # Positive: a user can save an address
  @smoke
  Scenario: User can save an address
    When the user saves the address
    Then the form is accepted
    And the form says "Address saved for Berlin, DE."

  # Negative: a user cannot save an address without a country
  @negative
  Scenario: User cannot save an address without a country
    When the user saves the address without a country
    Then the only error of the form is "Country is required."

  # Edge case: a postal code has 4 to 10 letters, numbers, spaces or hyphens
  @edge
  Scenario Outline: Postal code "<code>" is accepted
    When the user saves the address with the postal code "<code>"
    Then the form is accepted

    Examples:
      | code       |
      | 1234       |
      | SW1A 1AA   |
      | AB-12345-C |

  # Edge case: too short, too long or with another character
  @edge
  Scenario Outline: Postal code "<code>" is rejected
    When the user saves the address with the postal code "<code>"
    Then the only error of the form is "Postal code format is invalid."

    Examples:
      | code        |
      | 123         |
      | AB-12345-CD |
      | 1234#       |
