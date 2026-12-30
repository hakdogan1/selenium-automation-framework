package pages.uitesting;

import java.util.Map;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chromium.HasCdp;
import org.openqa.selenium.interactions.Actions;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/otp-login/ */
public class OtpLoginPage extends BasePage {
  private final By username = By.id("otp-login-username");
  private final By fetchOtp = By.cssSelector("[data-testid='otp-login-fetch']");
  private final By boxes = By.cssSelector("[data-testid^='otp-login-digit-']");
  private final By firstBox = By.id("otp-login-digit-0");
  private final By verifyOtp = By.cssSelector("[data-testid='otp-login-submit']");
  private final By result = By.cssSelector("[data-testid='otp-login-result']");

  public OtpLoginPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/otp-login/");
  }

  public void askForCode(String user) {
    type(username, user);
    click(fetchOtp);
  }

  /** Types like a user: the page goes to the next box after each digit. */
  public void typeCode(String code) {
    new Actions(driver).click(visible(firstBox)).sendKeys(code).perform();
  }

  /** Gives the whole text to the box at once. The clipboard of the computer does not change. */
  public void pasteCode(String code) {
    click(firstBox);
    ((HasCdp) driver).executeCdpCommand("Input.insertText", Map.of("text", code));
  }

  /** The text of every box: "1, 2, 3, 4, 5, 6" */
  public String digits(String expected) {
    return valueAfterWait(
        () ->
            driver.findElements(boxes).stream()
                .map(box -> box.getDomProperty("value"))
                .collect(Collectors.joining(", ")),
        expected);
  }

  public void verify() {
    click(verifyOtp);
  }

  public String state(String expected) {
    return valueAfterWait(() -> visible(result).getDomAttribute("data-state"), expected);
  }

  public String message(String expected) {
    return textAfterWait(result, expected);
  }
}
