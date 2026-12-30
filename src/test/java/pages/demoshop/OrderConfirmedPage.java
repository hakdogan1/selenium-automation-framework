package pages.demoshop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** https://qapractice.hakdogan.com/demo-shop/order-confirmed/ */
public class OrderConfirmedPage extends DemoShopPage {
  private final By orderNumber = By.cssSelector("[data-testid='order-number']");
  private final By total = By.xpath("//dt[.='Total']/following-sibling::dd[1]");

  public OrderConfirmedPage(WebDriver driver) {
    super(driver);
  }

  public String orderNumber(String expected) {
    return textAfterWait(orderNumber, expected);
  }

  public String total(String expected) {
    return textAfterWait(total, expected);
  }
}
