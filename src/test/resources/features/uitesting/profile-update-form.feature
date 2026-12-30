# https://qapractice.hakdogan.com/ui-testing/form-profile/

Feature: Profile Update Form

  Background:
    Given the Profile Update Form page is open
    And the profile is:
      | Display Name | Test Runner             |
      | Email        | qa.profile@example.test |
      | Phone        | 0301234567              |
      | Language     | de                      |
      | Timezone     | Europe/Berlin           |

  # Positive: a user can update the profile
  @smoke
  Scenario: User can update the profile
    When the user updates the profile
    Then the form is accepted
    And the form says "Profile updated."

  # Negative: a user cannot use a text file as a profile picture
  @negative
  Scenario: User cannot use a text file as a profile picture
    When the user updates the profile with the picture "avatar.txt"
    Then the only error of the form is "Upload invalid file type."
