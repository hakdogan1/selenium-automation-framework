# https://qapractice.hakdogan.com/db-testing/

@db @local
Feature: DB - Rules

  # Positive: the total of an order is the sum of its products
  @smoke
  Scenario: Every order total is the sum of its products
    When the test adds up the products of the orders 7001 to 7200
    Then all 200 orders have the same total as their products

  # Negative: two users cannot have the same email. 23505: this value must be unique
  @negative
  Scenario: The same email cannot be saved twice
    When a second user is saved with the email of the API user
    Then the database refuses it with the error code "23505"
    And the broken rule is "users_email_key"

  # Negative: every order needs a customer. 23503: the other row does not exist
  @negative
  Scenario: An order without a customer cannot be saved
    When an order is saved for the customer 999999, who does not exist
    Then the database refuses it with the error code "23503"
    And the broken rule is "orders_user_id_fkey"

  # Positive: no address stays without its user
  @regression
  Scenario: The addresses are deleted with the user
    When a new user with an address in "Berlin" is saved and deleted again
    Then the address in "Berlin" was there before and is deleted too

  # Negative: the read-only user can only read. 42501: no permission
  @negative
  Scenario: The read-only user cannot change data
    When the read-only user changes the prices
    Then the database refuses it with the error code "42501"
