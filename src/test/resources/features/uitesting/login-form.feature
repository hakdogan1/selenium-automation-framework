# https://qapractice.hakdogan.com/ui-testing/form-login/

Feature: Login Form

  Background:
    Given the Login Form page is open

  # Positive: a user can sign in with a correct email and password
  @smoke
  Scenario: User can sign in
    When the user signs in with the demo account
    Then the success message has the email of the demo account

  # Negative: a user cannot sign in with a wrong password
  @negative
  Scenario: User cannot sign in with a wrong password
    When the user signs in with the password "WrongPass1!"
    Then the error "Invalid password." is shown
