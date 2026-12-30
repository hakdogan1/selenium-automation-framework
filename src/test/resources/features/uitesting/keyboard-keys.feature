# https://qapractice.hakdogan.com/ui-testing/keyboard-keys/

Feature: Keyboard Keys

  Background:
    Given the Keyboard Keys page is open
    And the user clicks the keyboard input

  # Positive: a user can type letters, numbers and special characters
  @smoke
  Scenario: User can type letters, numbers and special characters
    When the user presses each key, the page shows its name and code:
      | key | code   |
      | a   | KeyA   |
      | 1   | Digit1 |
      | @   | Digit2 |
    Then the text in the field is "a1@"

  # Positive: the page shows when the user holds a modifier key. Meta is Command on a Mac
  @functional
  Scenario Outline: The page shows when the user holds <name>
    When the user holds the key "<key>"
    Then the page shows that "<name>" is "Pressed"
    When the user releases the key "<key>"
    Then the page shows that "<name>" is "Released"

    Examples:
      | name  | key     |
      | Ctrl  | Control |
      | Shift | Shift   |
      | Alt   | Alt     |
      | Meta  | Meta    |

  # Positive: a user can correct a text with the keyboard
  @functional
  Scenario: User can correct a text with the keyboard
    When the user types "cart" with the keyboard
    # Two letters back, then delete the letter before and the letter after the cursor
    And the user presses the keys "ArrowLeft, ArrowLeft, Backspace, Delete"
    Then the text in the field is "ct"

  # Positive: the page shows the name of each special key
  @functional
  Scenario: The page shows the name of each special key
    When the user presses each key, the page shows its name and code:
      | key        | code       |
      | Enter      | Enter      |
      | Space      | Space      |
      | Backspace  | Backspace  |
      | Delete     | Delete     |
      | ArrowUp    | ArrowUp    |
      | ArrowDown  | ArrowDown  |
      | ArrowLeft  | ArrowLeft  |
      | ArrowRight | ArrowRight |
      | Home       | Home       |
      | End        | End        |
      | PageUp     | PageUp     |
      | PageDown   | PageDown   |
      | Escape     | Escape     |
      | F2         | F2         |

  # Positive: Space adds a space and Enter adds a new line
  @functional
  Scenario: Space adds a space and Enter adds a new line
    When the user types "one" with the keyboard
    And the user presses the keys "Space"
    And the user types "two" with the keyboard
    And the user presses the keys "Enter"
    And the user types "three" with the keyboard
    Then the text in the field has the lines:
      | one two |
      | three   |

  # Positive: a user can copy, cut and paste a text
  @functional
  Scenario: User can copy, cut and paste a text
    When the user types "hello" with the keyboard
    And the user presses the shortcut for select all
    Then the last shortcut is "Select All"
    When the user presses the shortcut for copy
    Then the last shortcut is "Copy"
    When the user presses the shortcut for cut
    Then the last shortcut is "Cut"
    And the text in the field is ""
    When the user presses the shortcut for paste
    Then the last shortcut is "Paste"
    And the text in the field is "hello"

  # Positive: the page shows the keys the user presses together
  @functional
  Scenario Outline: The page shows <keys> when the user presses both keys
    When the user presses the keys "<keys>"
    Then the last shortcut is "<keys>"

    Examples:
      | keys            |
      | Shift+ArrowLeft |
      | Alt+ArrowUp     |

  # Positive: a user can move the focus with Tab
  @functional
  Scenario: User can move the focus with Tab
    When the user presses the keys "Tab"
    Then the focus is on "Reset"
    When the user presses the keys "Shift+Tab"
    Then the focus is on "Keyboard Input"

  # Negative: a user cannot copy without a selected text
  @negative
  Scenario: User cannot copy without a selected text
    When the user types "hello" with the keyboard
    And the user presses the shortcut for copy
    Then the last shortcut shows only the keys, not "Copy"

  # Positive: a user can reset the page
  @functional
  Scenario: User can reset the page
    When the user types "hello" with the keyboard
    And the user presses the shortcut for select all
    Then the last shortcut is "Select All"
    When the user presses a letter with Caps Lock on
    Then the page shows that "Caps Lock" is "On"
    When the user clicks Reset
    Then the text in the field is ""
    And the key, the code, the last shortcut and the focused field are empty
    And the page shows that "Caps Lock" is "Off"

  # Positive: the page shows if Caps Lock is on
  @functional
  Scenario: The page shows if Caps Lock is on
    When the user presses a letter with Caps Lock on
    Then the page shows that "Caps Lock" is "On"
    When the user presses a letter with Caps Lock off
    Then the page shows that "Caps Lock" is "Off"
