# https://qapractice.hakdogan.com/api-testing/

@api @local
Feature: API - Reports

  # Positive: wait for the report, then download it
  @smoke
  Scenario: User can download a report
    When the tester starts a report
    Then the API answers with the status 202
    And the answer has all fields of a report job
    When the report is ready
    And the tester downloads the report
    Then the API answers with the status 200
    And the file is a CSV file with the header "orderId,email,status,total,currency,createdAt" and at least one order

  # Negative: the file is not there yet
  @negative
  Scenario: User cannot download a report that is not ready
    When the tester starts a report
    And the tester downloads the report
    Then the API answers with the status 409
    And the error is "conflict"
    And the error message is "The export is not ready yet"
