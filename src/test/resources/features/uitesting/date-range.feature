# https://qapractice.hakdogan.com/ui-testing/date-range/

Feature: Date Range Picker

  Background:
    Given today is "2026-01-15" for the browser
    And the Date Range Picker page is open

  # Positive: a user can pick a start day and an end day
  @smoke
  Scenario: User can pick a start day and an end day
    When the user opens the range calendar
    And the user picks day 10 of the range
    Then the range is "09:00 - 10/01/2026 → —"
    When the user picks day 20 of the range
    Then the range is "09:00 - 10/01/2026 → 17:00 - 20/01/2026"

  # Positive: the page swaps the days when the end is before the start
  @functional
  Scenario: The page swaps the days when the end is before the start
    When the user opens the range calendar
    And the user picks day 20 of the range
    And the user picks day 10 of the range
    Then the range is "09:00 - 10/01/2026 → 17:00 - 20/01/2026"

  # Negative: without days the range stays empty
  @negative
  Scenario: Without days the range stays empty
    When the user changes the times to "06:00" and "22:00"
    Then the range is "— → —"
    When the user opens the range calendar
    And the user closes the range calendar
    Then the range calendar is closed
    And the range is "— → —"
