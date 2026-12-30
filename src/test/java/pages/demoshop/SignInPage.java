package pages.demoshop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** https://qapractice.hakdogan.com/demo-shop/sign-in/ */
public class SignInPage extends DemoShopPage {
  private final By email = By.id("email");
  private final By password = By.id("password");
  private final By signIn = By.xpath("//button[.='Sign in']");
  private final By error = By.cssSelector("form [role='alert']");

  public SignInPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openShopPage("sign-in/");
  }

  public void signIn(String user, String pass) {
    type(email, user);
    type(password, pass);
    click(signIn);
  }

  public String errorMessage(String expected) {
    return textAfterWait(error, expected);
  }
}
