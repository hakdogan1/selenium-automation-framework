# https://qapractice.hakdogan.com/ui-testing/javascript-alerts/

Feature: JavaScript Alerts

  Background:
    Given the JavaScript Alerts page is open

  # Positive: a user can close a simple alert
  @smoke
  Scenario: User can close a simple alert
    When the user opens the simple alert
    Then the window says "Deployment queued."
    When the user accepts the window
    Then the page shows the action "accepted"

  # Positive: a user can answer a question with OK or Cancel
  @smoke
  Scenario: User can accept or cancel a question
    When the user opens the question
    Then the window says "Approve production deploy?"
    When the user accepts the window
    Then the page shows the action "accepted"
    When the user opens the question
    And the user cancels the window
    Then the page shows the action "dismissed"

  # Negative: a user cannot send an empty text, so the page asks again
  @negative
  Scenario: User cannot send an empty text
    When the user opens the window that needs a text
    And the user sends the text ""
    Then the window says "A release tag is required."
    When the user accepts the window
    Then the window says "Enter a release tag (required):"
    When the user sends the text "v1.2.0"
    Then the page shows the text "v1.2.0"
