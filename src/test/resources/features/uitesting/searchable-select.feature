# https://qapractice.hakdogan.com/ui-testing/searchable-select/

Feature: Searchable Select

  Background:
    Given the Searchable Select page is open

  # Positive: a user can search for a country and select it
  @smoke
  Scenario: User can search for a country and select it
    When the user types "ger" in the country field
    Then the only country in the list is "Germany"
    When the user clicks the country "Germany"
    Then the selected country is "Germany"
    And the country field has the text "Germany"
    And the list of countries is closed

  # Negative: a search with no match shows a message
  @negative
  Scenario: A search with no match shows a message
    When the user types "zzz" in the country field
    Then the list of countries says "No matches."
    And no country is in the list
    And no country is selected

  # Positive: a user can select a country with only the keyboard
  @functional
  Scenario: User can select a country with only the keyboard
    When the user goes into the country field
    Then the list of countries is open
    When the user presses the down arrow in the country field
    Then the marked country is "Tunisia"
    When the user presses Enter in the country field
    Then the selected country is "Tunisia"
    And the list of countries is closed
