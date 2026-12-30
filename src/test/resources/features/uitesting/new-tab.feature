# https://qapractice.hakdogan.com/ui-testing/new-tab/

Feature: New Tab

  Background:
    Given the New Tab page is open

  # Positive: the link opens a new tab, and the first tab stays open
  @smoke
  Scenario: User can open a page in a new tab
    When the user opens the page in a new tab
    Then the address of the tab ends with "/new-tab/destination/"
    And the title of the tab is "Destination"
    And the title of the first tab is still "New Tab / Window"

  # Positive: the link in the new tab goes back to the first page
  @regression
  Scenario: User can go back in the new tab
    When the user opens the page in a new tab
    And the user clicks "← Back to module" in the new tab
    Then the address of the tab ends with "/ui-testing/new-tab/"
    And the title of the tab is "New Tab / Window"
