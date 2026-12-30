package pages.demoshop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** https://qapractice.hakdogan.com/demo-shop/cart/ */
public class CartPage extends DemoShopPage {
  private final By products = By.cssSelector("ul[aria-label='Products in the cart'] h2");
  private final By subtotal = By.cssSelector("[data-testid='cart-subtotal']");
  private final By promoCode = By.id("promo");
  private final By apply = By.xpath("//button[.='Apply']");
  private final By promoMessage = By.id("promo-result");
  private final By checkout = By.linkText("Go to checkout");

  public CartPage(WebDriver driver) {
    super(driver);
  }

  public String products(String expected) {
    return listAfterWait(products, expected);
  }

  public String subtotal(String expected) {
    return textAfterWait(subtotal, expected);
  }

  public void usePromoCode(String code) {
    type(promoCode, code);
    click(apply);
  }

  public String promoMessage(String expected) {
    return textAfterWait(promoMessage, expected);
  }

  public void goToCheckout() {
    click(checkout);
  }
}
