# https://qapractice.hakdogan.com/ui-testing/select/

Feature: Select

  Background:
    Given the Select page is open

  # Positive: a user can select every tool of the list
  @smoke
  Scenario Outline: User can select "<tool>"
    When the user selects the tool "<tool>"
    Then the page shows the tool "<tool>"

    Examples:
      | tool               |
      | Playwright         |
      | Selenium WebDriver |
      | Cypress            |
      | WebdriverIO        |
      | Appium             |
