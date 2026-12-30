package pages.demoshop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** What all pages of the Demo Shop have: the top of the shop and the Standard mode. */
public class DemoShopPage extends BasePage {
  private final By shopReady = By.cssSelector("[data-shop-ready='true']");
  private final By customer = By.cssSelector("[data-testid='customer-name']");
  private final By cart = By.xpath("//a[.//*[@data-testid='cart-count']]");

  public DemoShopPage(WebDriver driver) {
    super(driver);
  }

  /** The Standard mode has no planned bugs. */
  protected void openShopPage(String path) {
    openPage("/demo-shop/" + path + "?mode=standard");
    visible(shopReady);
  }

  /** The name of the customer, or "Sign in". */
  public String customerName(String expected) {
    return textAfterWait(customer, expected);
  }

  public void openCart() {
    click(cart);
  }
}
