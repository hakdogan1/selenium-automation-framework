# https://qapractice.hakdogan.com/api-testing/

@api @local
Feature: API - Users

  # Positive: the whole life of a user
  @smoke
  Scenario: Admin can add, change and delete a user
    When the admin adds the user "Sam" "Tester"
    Then the API answers with the status 201
    And the API shows the active customer "Sam" "Tester"
    When the admin changes the last name to "Changed"
    Then the API answers with the status 200
    And the API shows the active customer "Sam" "Changed"
    When the admin deletes the user
    Then the API answers with the status 204
    And the user does not exist any more

  # Negative: two users cannot have the same email
  @negative
  Scenario: Admin cannot add a user with an email that exists
    When the admin adds a user with the email of the API user
    Then the API answers with the status 409
    And the error is "conflict"

  # Negative: a customer may not read the list of all users
  @negative
  Scenario: Customer cannot see the list of users
    Given the API user is signed in
    When the user asks for the list of all users
    Then the API answers with the status 403
    And the error is "forbidden"
    And the answer has no "data"

  # Positive: only the role changes, and the answer says who changed it
  @regression
  Scenario: Admin can change the role of a user
    When the admin adds the user "Sam" "Tester"
    And the admin changes the role to "qa"
    Then the API answers with the status 200
    And the answer has all fields of a changed role
    And the answer says that the admin changed the role to "qa"
    And the API shows the user "Sam" "Tester" with the role "qa"
    When the admin deletes the user
    Then the API answers with the status 204

  # Negative: the orders still need their customer
  @negative
  Scenario: Admin cannot delete a user with orders
    When the admin deletes the user "u-1014"
    Then the API answers with the status 409
    And the error is "conflict"
    And the error message is "This user has orders or reviews and cannot be deleted"
    And the user "u-1014" still exists
