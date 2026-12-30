package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import java.util.Map;
import pages.uitesting.KeyboardKeysPage;
import steps.TestContext;

public class KeyboardKeysSteps {
  private final KeyboardKeysPage keyboardKeysPage;

  public KeyboardKeysSteps(TestContext context) {
    this.keyboardKeysPage = new KeyboardKeysPage(context.driver());
  }

  @Given("the Keyboard Keys page is open")
  public void openPage() {
    keyboardKeysPage.open();
  }

  @Given("the user clicks the keyboard input")
  public void clickInput() {
    keyboardKeysPage.clickInput();
  }

  @When("the user presses each key, the page shows its name and code:")
  public void pressEachKey(List<Map<String, String>> keys) {
    for (Map<String, String> row : keys) {
      keyboardKeysPage.press(row.get("key"));
      assertEquals(row.get("key"), keyboardKeysPage.keyName(row.get("key")));
      assertEquals(row.get("code"), keyboardKeysPage.code(row.get("code")));
    }
  }

  @When("the user types {string} with the keyboard")
  public void typeText(String text) {
    keyboardKeysPage.typeText(text);
  }

  @When("the user presses the keys {string}")
  public void pressKeys(String keys) {
    for (String key : keys.split(", ")) {
      keyboardKeysPage.press(key);
    }
  }

  @When("the user holds the key {string}")
  public void holdKey(String key) {
    keyboardKeysPage.hold(key);
  }

  @When("the user releases the key {string}")
  public void releaseKey(String key) {
    keyboardKeysPage.release(key);
  }

  @When("the user presses the shortcut for {}")
  public void pressShortcut(String name) {
    keyboardKeysPage.pressShortcut(name);
  }

  @When("the user presses a letter with Caps Lock {word}")
  public void pressLetterWithCapsLock(String state) {
    keyboardKeysPage.pressLetterWithCapsLock(state.equals("on"));
  }

  @When("the user clicks Reset")
  public void reset() {
    keyboardKeysPage.reset();
  }

  @Then("the text in the field is {string}")
  public void textIs(String expected) {
    assertEquals(expected, keyboardKeysPage.text(expected));
  }

  @Then("the text in the field has the lines:")
  public void textHasLines(List<String> lines) {
    textIs(String.join("\n", lines));
  }

  @Then("the page shows that {string} is {string}")
  public void keyStateIs(String name, String expected) {
    assertEquals(expected, keyboardKeysPage.keyState(name, expected));
  }

  @Then("the last shortcut is {string}")
  public void lastShortcutIs(String expected) {
    assertEquals(expected, keyboardKeysPage.lastShortcut(expected));
  }

  @Then("the last shortcut shows only the keys, not \"Copy\"")
  public void lastShortcutShowsKeys() {
    lastShortcutIs(keyboardKeysPage.copyKeys());
  }

  @Then("the focus is on {string}")
  public void focusIsOn(String expected) {
    assertEquals(expected, keyboardKeysPage.focusedField(expected));
    assertEquals(expected, keyboardKeysPage.activeElement());
  }

  @Then("the key, the code, the last shortcut and the focused field are empty")
  public void resultsAreEmpty() {
    assertEquals("—", keyboardKeysPage.keyName("—"));
    assertEquals("—", keyboardKeysPage.code("—"));
    assertEquals("—", keyboardKeysPage.lastShortcut("—"));
    assertEquals("—", keyboardKeysPage.focusedField("—"));
  }
}
