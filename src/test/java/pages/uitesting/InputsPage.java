package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/inputs/ */
public class InputsPage extends BasePage {
  private final By uiTestingLink = By.cssSelector("main a[href='/ui-testing/']");
  private final By inputsLink = By.cssSelector("main a[href='/ui-testing/inputs/']");
  private final By title = By.tagName("h1");
  private final By email = By.id("email");
  private final By password = By.id("password");
  private final By signIn = By.cssSelector("[data-testid='login-form'] button[type='submit']");
  private final By emailError = By.id("email-error");
  private final By message = By.cssSelector("[data-testid='input-result']");

  public InputsPage(WebDriver driver) {
    super(driver);
  }

  /** Goes to the page like a user, with two clicks. */
  public void openFromHomePage() {
    openPage("/");
    click(uiTestingLink);
    click(inputsLink);
    wait.until(ExpectedConditions.textToBe(title, "Inputs"));
    waitUntilReady();
  }

  public void enter(String user, String pass) {
    type(email, user);
    type(password, pass);
  }

  public void signIn() {
    click(signIn);
  }

  /** The error starts with a "!" icon in its own line. */
  public String emailError(String expected) {
    return valueAfterWait(() -> visible(emailError).getText().replaceFirst("^!\\s*", ""), expected);
  }

  /** The message in one line. The page draws its icon and the email as separate parts. */
  public String message(String expected) {
    return valueAfterWait(
        () -> visible(message).getText().replaceAll("\\s+", " ").replaceFirst("^[✓!] ?", ""), expected);
  }
}
