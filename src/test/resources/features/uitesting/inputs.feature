# https://qapractice.hakdogan.com/ui-testing/inputs/

Feature: Inputs

  Background:
    Given the user opens the home page and clicks UI Testing and Inputs

  # Positive: a user with a correct email and password can sign in
  @smoke
  Scenario: User can sign in
    When the user enters the email and password of the demo account
    And the user clicks Sign in
    Then the page welcomes the demo account

  # Negative: a user cannot sign in with a weak password
  @negative
  Scenario: User cannot sign in with a weak password
    When the user enters the email of the demo account and the password "123"
    And the user clicks Sign in
    Then the sign-in message is "Password does not meet all requirements yet."

  # Negative: a user cannot sign in with a wrong email
  @negative
  Scenario: User cannot sign in with a wrong email
    When the user enters the email "demo.hakdogan.com" and the password of the demo account
    And the user clicks Sign in
    Then the error under the email is "Please enter a valid email address."
    And the sign-in message is "Please enter a valid email address before submitting."
