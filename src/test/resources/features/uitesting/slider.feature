# https://qapractice.hakdogan.com/ui-testing/slider/

# The page has four planted bugs. All of them are on when the page opens
Feature: Slider Interaction Lab

  Background:
    Given the Slider page is open

  # Positive: a user can move the slider with the arrow keys
  @smoke
  Scenario: User can move the slider with the arrow keys
    Given every planted bug is off
    When the user presses the right arrow 3 times on the slider
    And the user presses the left arrow 1 time on the slider
    Then the slider is at 27
    And the submitted value is 27
    And the last interaction is "keyboard"

  # Negative: with the bug "keyboard blocked" the arrow keys do nothing
  @negative
  Scenario: With the bug "keyboard blocked" the arrow keys do nothing
    Given only the planted bug "keyboardBlocked" is on
    When the user presses the right arrow 1 time on the slider
    Then the newest input event is "value 25 · keyboard blocked"
    And the slider is at 25

  # Edge case: with the bug "drag stale" a mouse drag does not change the submitted value
  @edge
  Scenario: With the bug "drag stale" a mouse drag does not change the submitted value
    Given only the planted bug "dragStale" is on
    And the user sets the value to 50
    When the user drags the slider to the right end
    Then the slider is at 100
    And the submitted value is 50

  # Positive: a user can move the slider with the mouse
  @functional
  Scenario: User can move the slider with the mouse
    Given every planted bug is off
    And the user sets the value to 50
    When the user drags the slider to the right end
    Then the slider is at 100
    And the submitted value is 100
