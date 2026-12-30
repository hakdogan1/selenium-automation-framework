# https://qapractice.hakdogan.com/ui-testing/form-register/

Feature: Register Form

  Background:
    Given the Register Form page is open
    And the data of the new user is:
      | First Name       | Test                   |
      | Last Name        | Runner                 |
      | Username         | qa_runner_01           |
      | Email            | qa.runner@example.test |
      | Password         | Passw0rd!              |
      | Confirm Password | Passw0rd!              |
      | Country          | DE                     |
      | Terms            | yes                    |

  # Positive: a user can register with correct data
  @smoke
  Scenario: User can register
    When the user registers
    Then the form is accepted
    And the form says "Registration success for qa_runner_01."

  # Negative: a user cannot register with two different passwords
  @negative
  Scenario: User cannot register with two different passwords
    When the user registers and confirms the password with "Passw0rd?"
    Then the only error of the form is "Passwords must match."

  # Negative: an empty form shows every error, in the order of the fields
  @negative
  Scenario: Empty form shows every error
    When the user registers with an empty form
    Then the form says "10 validation issues found."
    And the errors of the form are:
      | First Name is required.                 |
      | Last Name is required.                  |
      | Username is required.                   |
      | Email is required.                      |
      | Password is required.                   |
      | Confirm Password is required.           |
      | Country is required.                    |
      | Email must be a valid email address.    |
      | Password must be at least 8 characters. |
      | Terms checkbox is required.             |
