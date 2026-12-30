# https://qapractice.hakdogan.com/demo-shop/sign-in/

Feature: Demo Shop - Sign In

  Background:
    Given the shop Sign In page is open

  # Positive: a customer can sign in with a correct email and password
  @smoke
  Scenario: Customer can sign in
    When the customer signs in with the demo account
    Then the top of the shop shows "Demo Customer"

  # Negative: a customer cannot sign in with a wrong password
  @negative
  Scenario: Customer cannot sign in with a wrong password
    When the customer signs in with the password "WrongPass1!"
    Then the sign-in error is "The email or the password is wrong."
    And the top of the shop shows "Sign in"
