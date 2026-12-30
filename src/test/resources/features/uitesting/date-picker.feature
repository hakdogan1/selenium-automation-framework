# https://qapractice.hakdogan.com/ui-testing/date-picker/

Feature: Date Picker

  Background:
    Given today is "2026-01-15" for the browser
    And the Date Picker page is open

  # Positive: a user can pick a day
  @smoke
  Scenario: User can pick a day
    When the user opens the calendar
    And the user picks day 10
    Then the date field is "09:00 - 10/01/2026"
    And the calendar is closed

  # Negative: without a day the field stays empty
  @negative
  Scenario: Without a day the field stays empty
    When the user changes the time to "14:30"
    Then the date field is ""
    When the user opens the calendar
    And the user closes the calendar
    Then the calendar is closed
    And the date field is ""
