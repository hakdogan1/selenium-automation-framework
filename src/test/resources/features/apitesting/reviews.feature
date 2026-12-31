# https://qapractice.hakdogan.com/api-testing/

@api @local
Feature: API - Reviews

  # Positive: order, delivery, review
  @smoke
  Scenario: Customer can review a delivered product
    Given the new customer "Sam" "Tester" is signed in
    And the customer has a delivered order with 1 piece of "ST-05"
    When the customer reviews "ST-05" with 5 stars and "Good and useful."
    Then the API answers with the status 201
    And the answer has all fields of a review
    And the review of "ST-05" has 5 stars and "Good and useful."
    And everybody can read this review of "ST-05" by "Sam"
    And the answer has all fields of a review list
    And the average rating is right

  # Negative: only buyers can write a review
  @negative
  Scenario: Customer cannot review a product without an order
    Given the new customer "Sam" "Tester" is signed in
    When the customer reviews "ST-05" with 5 stars and "Good and useful."
    Then the API answers with the status 403
    And the error is "forbidden"
    And the error message is "Only a delivered product can be reviewed"
    And the admin can delete the customer, because no review was saved
