# https://qapractice.hakdogan.com/api-testing/

@api @local
Feature: API - Change Log

  # Positive: every change leaves a line with the name of the person
  @smoke
  Scenario: Admin can see who added a user
    When the admin adds the user "Sam" "Tester"
    And the admin reads the change log about "user.created"
    Then the API answers with the status 200
    And the answer has all fields of a change log
    And the change log says that the admin added this user
    When the admin deletes the user
    Then the API answers with the status 204

  # Negative: only an admin may read the change log
  @negative
  Scenario: QA cannot see the change log
    When the tester asks for the change log
    Then the API answers with the status 403
    And the error is "forbidden"
    And the answer has no "data"
