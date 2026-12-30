# https://qapractice.hakdogan.com/ui-testing/multi-select/

Feature: Multi Select

  Background:
    Given the Multi Select page is open

  # Positive: a user can pick two skills. Both are shown in the same order
  @smoke
  Scenario: User can pick more than one skill
    When the user picks the skill "Playwright"
    And the user picks the skill "k6"
    Then the picked skills are "Playwright, k6"
    And the message about no skills is gone

  # Negative: after the only skill is removed, the page shows that nothing is picked
  @negative
  Scenario: After the only skill is removed, nothing is picked
    When the user picks the skill "Selenium"
    And the user removes the skill "Selenium"
    Then no skill is picked
    And the skills box says "No skills picked yet."
