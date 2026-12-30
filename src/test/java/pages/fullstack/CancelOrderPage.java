package pages.fullstack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import pages.BasePage;

/** https://qapractice.hakdogan.com/full-stack-testing/cancel-order/ */
public class CancelOrderPage extends BasePage {
  private final By customer = By.id("customer");
  private final By product = By.id("product");
  private final By quantity = By.id("quantity");
  private final By createOrder = By.xpath("//button[normalize-space()='Create order']");
  private final By cancelOrder = By.xpath("//button[normalize-space()='Cancel order']");
  // The button of step 1. Its text changes with the state of the order
  private final By stepButton = By.xpath("//li[.//h2[normalize-space()='1. Screen (UI)']]//button");
  private final By message = By.cssSelector("[aria-label='Order result'] > p");
  private final By refund = By.xpath("//*[@aria-label='Order result']//dt[.='Refund']/following-sibling::dd");
  private final By orderId = By.id("order-id");
  private final By sendRequest = By.xpath("//button[normalize-space()='Send request']");
  private final By runQuery = By.xpath("//button[normalize-space()='Run query']");
  private final By checkAnswer = By.xpath("//button[normalize-space()='Check my answer']");
  private final By result = By.cssSelector("[aria-label='Comparison result'] p:last-child");

  public CancelOrderPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/full-stack-testing/cancel-order/");
  }

  public void createOrder(String customerName, int pieces, String productName) {
    select(customer, customerName);
    select(product, productName);
    type(quantity, String.valueOf(pieces));
    click(createOrder);
  }

  public void cancelOrder() {
    click(cancelOrder);
  }

  public String message(String expected) {
    return textAfterWait(message, expected);
  }

  public String refund(String expected) {
    return textAfterWait(refund, expected);
  }

  public String orderId() {
    return visible(orderId).getText();
  }

  /** Steps 2 and 3 on the page. */
  public void readApiAndDatabase() {
    click(sendRequest);
    click(runQuery);
  }

  public void decide(String answer) {
    click(By.xpath("//fieldset[legend[starts-with(., 'Is there a bug?')]]//label[normalize-space()='" + answer + "']"));
    click(checkAnswer);
  }

  public String result(String expected) {
    return textAfterWait(result, expected);
  }

  public String cancelButtonText(String expected) {
    return textAfterWait(stepButton, expected);
  }

  public boolean cancelButtonIsOn() {
    return visible(stepButton).isEnabled();
  }

  /** The list is off until the page is connected, and the names come from the API. So the test waits for both. */
  private void select(By list, String name) {
    wait.until(ExpectedConditions.elementToBeClickable(list));
    wait.until(
        page -> {
          new Select(page.findElement(list)).selectByVisibleText(name);
          return true;
        });
  }
}
