# https://qapractice.hakdogan.com/ui-testing/checkbox/

Feature: Checkboxes

  Background:
    Given the Checkboxes page is open

  # Positive: "Select all" checks and unchecks every box
  @smoke
  Scenario: "Select all" checks and unchecks every box
    When the user checks the box "Select all squads"
    Then the checked boxes are "Identity, Wallet, Admin"
    And the state of the boxes is "all selected"
    When the user unchecks the box "Select all squads"
    Then the checked boxes are ""
    And the state of the boxes is "none selected"

  # Positive: "Select all" is half selected when only one box is checked
  @functional
  Scenario: "Select all" is half selected when only one box is checked
    When the user checks the box "Wallet"
    Then the box "Select all squads" is half selected
    And the state of the boxes is "indeterminate"

  # Negative: "Select all" does not stay checked when one box is unchecked
  @negative
  Scenario: "Select all" does not stay checked when one box is unchecked
    When the user checks the box "Select all squads"
    And the user unchecks the box "Admin"
    Then the box "Select all squads" is half selected
    And the state of the boxes is "indeterminate"
