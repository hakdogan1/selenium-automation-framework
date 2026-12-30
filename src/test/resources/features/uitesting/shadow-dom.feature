# https://qapractice.hakdogan.com/ui-testing/shadow-dom/

Feature: Shadow DOM

  Background:
    Given the Shadow DOM page is open

  # Positive: every click on the button adds one to the counter
  @smoke
  Scenario: Every click adds one to the counter
    Then the counter in the shadow DOM is 0
    When the user clicks the button in the shadow DOM 2 times
    Then the counter in the shadow DOM is 2
