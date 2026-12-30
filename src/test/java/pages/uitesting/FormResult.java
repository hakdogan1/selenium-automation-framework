package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** The box with the result of a form. All forms of UI Testing have the same one. */
public class FormResult extends BasePage {
  private final By box = By.cssSelector("[data-testid^='form-'][data-testid$='-result']");
  // The first paragraph is the title of the result box
  private final By message = By.cssSelector("[data-testid^='form-'][data-testid$='-result'] p:nth-of-type(2)");
  // Each error starts with a "!" icon, which is hidden from screen readers
  private final By errors =
      By.cssSelector("[data-testid^='form-'][data-testid$='-result'] li span:not([aria-hidden])");

  public FormResult(WebDriver driver) {
    super(driver);
  }

  /** idle, success or error */
  public String state(String expected) {
    return valueAfterWait(() -> visible(box).getDomAttribute("data-state"), expected);
  }

  public String message(String expected) {
    return textAfterWait(message, expected);
  }

  /** All errors as "A, B, C". No error gives "". */
  public String errors(String expected) {
    return listAfterWait(errors, expected);
  }
}
