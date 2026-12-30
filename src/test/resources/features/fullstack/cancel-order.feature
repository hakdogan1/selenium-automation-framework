# https://qapractice.hakdogan.com/full-stack-testing/cancel-order/

@fullstack @local
Feature: Full Stack - Cancel Order

  Background:
    Given the Cancel Order page is open

  # Positive: after a cancel, the page, the API and the database say the same
  @smoke
  Scenario: A cancelled order is the same in UI, API and DB
    When the customer "Mia Schmidt" orders 2 pieces of "Playwright Course" on the page
    And the customer cancels the order on the page
    Then the page says "Order cancelled" with the refund "$298.00"
    And the API shows the order as "cancelled" and the payment of 298.00 as "refunded"
    And the database has exactly this cancelled order:
      | status    | payment  | amount | came_back |
      | cancelled | refunded | 298.00 | 2         |
    When the customer reads the API and the database on the page and decides "No bug"
    Then the page says "Test result: PASS · 5 passed, 0 failed"

  # Negative: without an order there is nothing to cancel
  @negative
  Scenario: User cannot cancel without an order
    Then the cancel button is off and says "Create an order first"
