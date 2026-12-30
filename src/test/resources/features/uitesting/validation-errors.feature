# https://qapractice.hakdogan.com/ui-testing/form-validation-errors/

Feature: Validation Errors

  Background:
    Given the Validation Errors page is open

  # Negative: every button shows only its own error
  @smoke
  Scenario: Every button shows its own error
    Then every button shows its own error:
      | Empty submit            | Required fields are missing.                          |
      | Invalid email           | Invalid email format.                                 |
      | Short password          | Password is shorter than 8 characters.                |
      | Mismatched passwords    | Passwords do not match.                               |
      | Invalid phone           | Phone number must be numeric.                         |
      | Expired card            | Expired card cannot be used.                          |
      | Invalid CVV             | Invalid CVV length.                                   |
      | Unchecked terms         | Terms checkbox is required.                           |
      | Server error simulation | Server error simulation: 500 response, retry allowed. |
