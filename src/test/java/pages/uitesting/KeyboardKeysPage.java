package pages.uitesting;

import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/keyboard-keys/ */
public class KeyboardKeysPage extends BasePage {
  private static final Map<String, String> SHORTCUT_LETTERS =
      Map.of("select all", "a", "copy", "c", "cut", "x", "paste", "v");

  private final By input = By.id("kk-input");
  private final By key = testId("key");
  private final By code = testId("code");
  private final By lastShortcut = testId("shortcut");
  private final By focusedField = testId("focused");
  private final By reset = testId("reset");

  public KeyboardKeysPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/keyboard-keys/");
  }

  public void clickInput() {
    click(input);
  }

  /** Sends the text to the field that has the focus. */
  public void typeText(String text) {
    new Actions(driver).sendKeys(text).perform();
  }

  /** "a", "ArrowLeft" or keys together: "Shift+ArrowLeft" */
  public void press(String keys) {
    String[] names = keys.split("\\+");
    Actions actions = new Actions(driver);
    for (int i = 0; i < names.length - 1; i++) {
      actions.keyDown(toKey(names[i]));
    }
    actions.sendKeys(toKey(names[names.length - 1]));
    for (int i = names.length - 2; i >= 0; i--) {
      actions.keyUp(toKey(names[i]));
    }
    actions.perform();
  }

  public void hold(String name) {
    new Actions(driver).keyDown(toKey(name)).perform();
  }

  public void release(String name) {
    new Actions(driver).keyUp(toKey(name)).perform();
  }

  public void pressShortcut(String name) {
    new Actions(driver).keyDown(SHORTCUT).sendKeys(SHORTCUT_LETTERS.get(name)).keyUp(SHORTCUT).perform();
  }

  /** Selenium cannot turn on the real Caps Lock, so the page gets the event of the key from JavaScript. */
  public void pressLetterWithCapsLock(boolean on) {
    ((JavascriptExecutor) driver)
        .executeScript(
            "arguments[0].dispatchEvent(new KeyboardEvent('keydown',"
                + " {key: arguments[1] ? 'A' : 'a', code: 'KeyA', modifierCapsLock: arguments[1], bubbles: true}))",
            visible(input),
            on);
  }

  public void reset() {
    click(reset);
  }

  public String text(String expected) {
    return fieldAfterWait(input, expected);
  }

  public String keyName(String expected) {
    return textAfterWait(key, expected);
  }

  public String code(String expected) {
    return textAfterWait(code, expected);
  }

  public String lastShortcut(String expected) {
    return textAfterWait(lastShortcut, expected);
  }

  /** What the page writes for the copy keys when nothing is copied. */
  public String copyKeys() {
    return SHORTCUT == Keys.COMMAND ? "Meta+C" : "Ctrl+C";
  }

  public String focusedField(String expected) {
    return textAfterWait(focusedField, expected);
  }

  /** The name of the element that really has the focus. */
  public String activeElement() {
    return driver.switchTo().activeElement().getAccessibleName();
  }

  /** The state of Ctrl, Shift, Alt, Meta or Caps Lock, for example "Pressed" or "On". */
  public String keyState(String name, String expected) {
    By box = testId(name.equals("Caps Lock") ? "caps-lock" : "mod-" + name.toLowerCase());
    return valueAfterWait(() -> visible(box).getText().replaceFirst("(?s).*\\s", ""), expected);
  }

  private static By testId(String name) {
    return By.cssSelector("[data-testid='kk-" + name + "']");
  }

  /** "ArrowLeft" is Keys.ARROW_LEFT. A single letter stays the same. */
  private static CharSequence toKey(String name) {
    return switch (name) {
      case "Backspace" -> Keys.BACK_SPACE;
      // Keys.ENTER is the key of the number pad
      case "Enter" -> Keys.RETURN;
      default ->
          name.length() == 1 ? name : Keys.valueOf(name.replaceAll("([a-z])([A-Z])", "$1_$2").toUpperCase());
    };
  }
}
