# https://qapractice.hakdogan.com/ui-testing/otp-login/

Feature: OTP Login

  Background:
    Given the OTP Login page is open
    And the user "qa-runner" asks for a code
    And the OTP message is "Demo OTP sent. Use 123456 for this lab."

  # Positive: a user can sign in with the correct code
  @smoke
  Scenario: User can sign in with the correct code
    When the user types the code "123456"
    And the user clicks Verify OTP
    Then the sign-in with the code is successful
    And the OTP message is "OTP verified. Login successful."

  # Negative: a user cannot sign in with a wrong code
  @negative
  Scenario: User cannot sign in with a wrong code
    When the user types the code "654321"
    And the user clicks Verify OTP
    Then the sign-in with the code is refused
    And the OTP message is "Invalid OTP. Try 123456 for this lab."

  # Edge case: a pasted code fills all six boxes
  @edge
  Scenario: User can paste the code
    When the user pastes the code "123456" into the first box
    Then the six boxes have the digits "1, 2, 3, 4, 5, 6"
    When the user clicks Verify OTP
    Then the OTP message is "OTP verified. Login successful."
