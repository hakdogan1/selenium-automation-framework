# https://qapractice.hakdogan.com/api-testing/

@api @local
Feature: API - Sign In

  # Positive: the token of a sign-in really works
  @smoke
  Scenario: User can sign in
    When the API user signs in
    Then the API answers with the status 201
    And the token opens the profile of the user

  # Negative: a wrong password gives no token
  @negative
  Scenario: User cannot sign in with a wrong password
    When the API user signs in with the password "wrong-password"
    Then the API answers with the status 401
    And the error is "unauthorized"
    And the answer has no "token"
