# https://qapractice.hakdogan.com/ui-testing/form-multi-step/

Feature: Multi-Step Form

  Background:
    Given the Multi-Step Form page is open

  # Positive: a user can complete all five steps
  @smoke
  Scenario: User can complete all five steps
    When the user enters the name "Test" and the email "qa.wizard@example.test"
    And the user clicks Next
    And the user enters the address "Teststrasse 1" and the city "Berlin"
    And the user clicks Next
    And the user chooses the language "Turkish"
    And the user clicks Next
    Then the review is "Test · qa.wizard@example.test · Teststrasse 1, Berlin"
    When the user clicks Next
    Then the open step is "Step 5 of 5: Submit"
    When the user submits the steps
    Then the form is accepted
    And the form says "Multi-step form submitted successfully."

  # Negative: a user cannot leave step 1 when it is empty
  @negative
  Scenario: User cannot leave step 1 when it is empty
    When the user clicks Next
    Then the errors of the form are:
      | First Name is required. |
      | Email must be valid.    |
    And the open step is "Step 1 of 5: Personal Info"

  # Positive: Back keeps what the user typed
  @functional
  Scenario: Back keeps what the user typed
    When the user enters the name "Test" and the email "qa.wizard@example.test"
    And the user clicks Next
    Then the open step is "Step 2 of 5: Address"
    When the user clicks Back
    Then the open step is "Step 1 of 5: Personal Info"
    And step 1 still has the name "Test" and the email "qa.wizard@example.test"
