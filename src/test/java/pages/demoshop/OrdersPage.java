package pages.demoshop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

/** https://qapractice.hakdogan.com/demo-shop/orders/ */
public class OrdersPage extends DemoShopPage {
  private final By search = By.xpath("//label[contains(., 'Search orders')]//input");
  private final By status = By.xpath("//label[contains(., 'Status')]//select");
  private final By orderNumbers = By.cssSelector("[aria-label='Orders table'] tbody tr > :first-child");
  private final By noOrders = By.xpath("//p[.='No orders found.']");

  public OrdersPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openShopPage("orders/");
  }

  public void chooseStatus(String name) {
    new Select(visible(status)).selectByVisibleText(name);
  }

  public void searchFor(String text) {
    type(search, text);
  }

  public String orderNumbers(String expected) {
    return listAfterWait(orderNumbers, expected);
  }

  public String message(String expected) {
    return textAfterWait(noOrders, expected);
  }
}
