# https://qapractice.hakdogan.com/ui-testing/file-upload/

Feature: File Upload

  Background:
    Given the File Upload page is open

  # Positive: a user can choose a PNG picture and see it
  @smoke
  Scenario: User can choose a PNG picture
    When the user chooses the file "qa-avatar.png"
    Then the page shows the file name "qa-avatar.png"
    And the picture is shown
    And no upload error is shown

  # Negative: a user cannot choose a PDF file, because the page needs a picture
  @negative
  Scenario: User cannot choose a PDF file
    When the user chooses the file "qa-report.pdf"
    Then the upload error is "Unsupported file type. Use a PNG or JPG."
    And no picture is shown

  # Negative: a picture can have 1 MB at most. This one has 1 byte more
  @negative
  Scenario: User cannot choose a picture that is too big
    When the user chooses a PNG picture with 1048577 bytes
    Then the upload error is "File exceeds 1MB cap."
    And no picture is shown
