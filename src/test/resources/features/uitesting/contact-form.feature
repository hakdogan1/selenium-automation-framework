# https://qapractice.hakdogan.com/ui-testing/form-contact/

Feature: Contact Form

  Background:
    Given the Contact Form page is open
    And the contact message is:
      | Full Name | Test Runner                                          |
      | Email     | qa.contact@example.test                              |
      | Subject   | Checkout total is blank                              |
      | Message   | The order total stays empty after applying a coupon. |

  # Positive: a user can send a message
  @smoke
  Scenario: User can send a message
    When the user sends the contact message
    Then the form is accepted
    And the form says "Contact request sent."

  # Negative: a user cannot send a message with a wrong email. This one has a space
  @negative
  Scenario: User cannot send a message with a wrong email
    When the user sends the contact message with the email "qa contact@example.test"
    Then the only error of the form is "Email must be valid."
