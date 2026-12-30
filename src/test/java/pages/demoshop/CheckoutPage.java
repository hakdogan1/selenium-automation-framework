package pages.demoshop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** https://qapractice.hakdogan.com/demo-shop/checkout/ */
public class CheckoutPage extends DemoShopPage {
  private final By name = By.id("checkout-name");
  private final By street = By.id("checkout-street");
  private final By postcode = By.id("checkout-postcode");
  private final By city = By.id("checkout-city");
  private final By postcodeError = By.id("checkout-postcode-error");
  private final By placeOrder = By.xpath("//button[.='Place order']");

  public CheckoutPage(WebDriver driver) {
    super(driver);
  }

  /** The email is already there. It belongs to the account. */
  public void order(String code) {
    type(name, "Test Customer");
    type(street, "Test Street 1");
    type(postcode, code);
    type(city, "Testville");
    click(placeOrder);
  }

  public String postcodeError(String expected) {
    return textAfterWait(postcodeError, expected);
  }

  public boolean isOpen() {
    return driver.getCurrentUrl().contains("/demo-shop/checkout/") && visible(placeOrder).isDisplayed();
  }
}
