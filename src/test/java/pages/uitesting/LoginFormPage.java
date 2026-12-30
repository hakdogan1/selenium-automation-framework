package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/form-login/ */
public class LoginFormPage extends BasePage {
  private final By email = By.id("form-login-email");
  private final By password = By.id("form-login-password");
  private final By signIn = By.cssSelector("[data-testid='form-login-submit']");
  // The first paragraph is the title of the result box
  private final By message = By.cssSelector("[data-testid='form-login-result'] p:nth-of-type(2)");
  // Each error starts with a "!" icon, which is hidden from screen readers
  private final By error = By.cssSelector("[data-testid='form-login-result'] li span:not([aria-hidden])");

  public LoginFormPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/form-login/");
  }

  public void signIn(String user, String pass) {
    type(email, user);
    type(password, pass);
    click(signIn);
  }

  public String message(String expected) {
    return textAfterWait(message, expected);
  }

  public String errorMessage(String expected) {
    return textAfterWait(error, expected);
  }
}
