# https://qapractice.hakdogan.com/api-testing/

@api @local
Feature: API - Products

  # Positive: the filter shows only the right products
  @smoke
  Scenario: User can filter the products
    When the user asks for "Books" up to 40 dollars
    Then the API answers with the status 200
    And the answer has all fields of a product list
    And every product is in "Books" and costs at most 40 dollars

  # Negative: a product that does not exist
  @negative
  Scenario: User cannot open a product that does not exist
    When the user opens the product "NO-SUCH-PRODUCT"
    Then the API answers with the status 404
    And the error is "not_found"
    And the error message is "Product was not found"

  # Positive: the pages together show every product once
  @regression
  Scenario: User can open the second page of products
    When the user opens page 2 of "Stationery" with 5 products on a page
    Then the API answers with the status 200
    And the answer has all fields of a product list
    And the answer is page 2 and page 1 and 2 show every product of "Stationery" once

  # Negative: one page has a limit
  @negative
  Scenario: User cannot ask for more than 100 products
    When the user asks for 101 products
    Then the API answers with the status 400
    And the error is "bad_request"
    And the error names the field "limit"
    And the answer has no "data"

  # Positive: two requests must tell the same number
  @regression
  Scenario: Categories show the right number of products
    When the user asks for the categories
    Then the API answers with the status 200
    And the answer has all fields of a category list
    And the category "Books" has the same number of products as the product list

  # Positive: the whole life of a product
  @smoke
  Scenario: Admin can add, change and delete a product
    When the admin adds a product
    Then the API answers with the status 201
    And the answer has all fields of a product
    And the answer has the values of the product
    When the admin changes the price to 24.50
    Then the API answers with the status 200
    And the shop shows the same product for 24.50
    When the admin deletes the product
    Then the API answers with the status 204
    And the shop does not have the product

  # Negative: only an admin may change the shop
  @negative
  Scenario: QA cannot add a product
    When the tester adds a product
    Then the API answers with the status 403
    And the error is "forbidden"
    And the shop does not have the product
