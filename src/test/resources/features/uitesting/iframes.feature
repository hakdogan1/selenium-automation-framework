# https://qapractice.hakdogan.com/ui-testing/iframes/

Feature: Iframes

  Background:
    Given the Iframes page is open

  # Positive: a user can send a message from a form inside a frame
  @smoke
  Scenario: User can send a message from a frame
    Then the page got 0 messages
    When the user types the message "Checkout page shows a blank total" in the frame
    And the user clicks Send message in the frame
    Then the page got 1 message

  # Negative: Enter does not send the message. The button sends it once, not two times
  @negative
  Scenario: Enter does not send the message
    When the user types the message "Checkout page shows a blank total" in the frame
    And the user presses Enter in the frame
    Then the page got 0 messages
    When the user clicks Send message in the frame
    Then the page got 1 message
