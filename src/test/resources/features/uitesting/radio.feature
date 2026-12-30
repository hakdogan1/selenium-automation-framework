# https://qapractice.hakdogan.com/ui-testing/radio/

Feature: Radio Buttons

  Background:
    Given the Radio Buttons page is open

  # Positive: a user can choose each plan, and only one at a time
  @smoke
  Scenario Outline: User can choose the <plan> plan
    When the user clicks the plan "<plan>"
    Then the page shows the plan "<plan>"
    And the only selected plan is "<plan>"

    Examples:
      | plan       |
      | Starter    |
      | Pro        |
      | Enterprise |

  # Negative: a second click does not remove the selection
  @negative
  Scenario: A second click does not remove the selection
    # Starter is already selected when the page opens
    When the user clicks the plan "Starter"
    Then the only selected plan is "Starter"
    And the page shows the plan "Starter"
