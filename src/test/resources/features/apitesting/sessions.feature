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

  # Positive: after the sign-out the token does not work any more
  @regression
  Scenario: User can sign out
    Given the API user is signed in
    And the token opens the profile of the user
    When the user signs out
    Then the API answers with the status 204
    And the token does not open the profile any more

  # Negative: orders are private
  @negative
  Scenario: User cannot see orders without a token
    When a visitor asks for the orders
    Then the API answers with the status 401
    And the error is "unauthorized"
    And the answer has no "data"
