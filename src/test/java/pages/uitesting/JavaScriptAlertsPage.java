package pages.uitesting;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/javascript-alerts/ */
public class JavaScriptAlertsPage extends BasePage {
  private final By simpleAlert = By.id("js-alert-trigger");
  private final By question = By.id("js-confirm-trigger");
  private final By requiredText = By.id("js-prompt-required-trigger");
  private final By action = By.cssSelector("[data-testid='js-dialog-result'] p:nth-of-type(2)");
  private final By sentText = By.cssSelector("[data-testid='js-prompt-value']");

  public JavaScriptAlertsPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/javascript-alerts/");
  }

  public void openSimpleAlert() {
    click(simpleAlert);
  }

  public void openQuestion() {
    click(question);
  }

  public void openRequiredText() {
    click(requiredText);
  }

  public String alertText() {
    return alert().getText();
  }

  public void accept() {
    alert().accept();
  }

  public void cancel() {
    alert().dismiss();
  }

  public void send(String text) {
    Alert alert = alert();
    alert.sendKeys(text);
    alert.accept();
  }

  public String action(String expected) {
    return textAfterWait(action, expected);
  }

  public String sentText(String expected) {
    return textAfterWait(sentText, expected);
  }

  /** An alert is not a part of the page, so there is no locator for it. */
  private Alert alert() {
    return wait.until(ExpectedConditions.alertIsPresent());
  }
}
