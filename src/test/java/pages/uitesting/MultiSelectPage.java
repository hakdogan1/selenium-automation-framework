package pages.uitesting;

import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/multi-select/ */
public class MultiSelectPage extends BasePage {
  private final By pickedSkills = By.cssSelector("[data-testid^='ms-chip-']");
  private final By message = By.cssSelector("[data-testid='skills-picker'] > div p");

  public MultiSelectPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/multi-select/");
  }

  /** These are buttons and not a select element, so the Select class cannot be used. */
  public void pick(String skill) {
    click(By.id("ms-" + skill.toLowerCase()));
  }

  public void remove(String skill) {
    click(By.cssSelector("[data-testid='ms-remove-" + skill.toLowerCase() + "']"));
  }

  public void waitUntilNothingIsPicked() {
    waitUntilGone(pickedSkills);
  }

  public String message(String expected) {
    return textAfterWait(message, expected);
  }

  /** Each picked skill has its name and a "×" button. */
  public String picked(String expected) {
    return valueAfterWait(
        () ->
            driver.findElements(pickedSkills).stream()
                .map(skill -> skill.getText().replace("×", "").strip())
                .collect(Collectors.joining(", ")),
        expected);
  }

  public void waitUntilMessageIsGone() {
    waitUntilGone(message);
  }
}
