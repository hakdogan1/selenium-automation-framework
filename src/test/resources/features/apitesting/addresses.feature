# https://qapractice.hakdogan.com/api-testing/

@api @local
Feature: API - Addresses

  # Positive: the address is in the list, and after the delete it is not
  @smoke
  Scenario: Customer can add and delete an address
    Given the API user is signed in
    When the user adds this address:
      | type       | shipping      |
      | street     | Main Street 1 |
      | city       | Berlin        |
      | postalCode | 10115         |
      | country    | DE            |
    Then the API answers with the status 201
    And the answer has all fields of an address
    And the answer has these values:
      | type       | shipping      |
      | street     | Main Street 1 |
      | city       | Berlin        |
      | postalCode | 10115         |
      | country    | DE            |
    And the address is in the list of the user
    When the user deletes the address
    Then the API answers with the status 204
    And the address is not in the list of the user

  # Negative: a customer may change only the own data
  @negative
  Scenario: Customer cannot add an address for another user
    Given the test knows the addresses of the user "u-1003"
    And the API user is signed in
    When the user adds this address for the user "u-1003":
      | type       | shipping      |
      | street     | Main Street 1 |
      | city       | Berlin        |
      | postalCode | 10115         |
      | country    | DE            |
    Then the API answers with the status 403
    And the error is "forbidden"
    And the user "u-1003" has the same addresses as before
