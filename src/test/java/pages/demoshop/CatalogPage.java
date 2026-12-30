package pages.demoshop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** https://qapractice.hakdogan.com/demo-shop/ */
public class CatalogPage extends DemoShopPage {
  private final By addedPanel = By.cssSelector("dialog[aria-labelledby='added-title']");
  private final By continueShopping = By.xpath("//dialog//button[.='Continue shopping']");

  public CatalogPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openShopPage("");
  }

  public void addToCart(String product) {
    click(buttonOf(product, "Add to cart"));
    closeAddedPanel();
  }

  /** A product with sizes asks for the size first. */
  public void addToCart(String product, String size) {
    click(buttonOf(product, "Add to cart"));
    click(buttonOf(product, size));
    closeAddedPanel();
  }

  private By buttonOf(String product, String button) {
    return By.xpath("//li[.//h3[.='" + product + "']]//button[.='" + button + "']");
  }

  private void closeAddedPanel() {
    click(continueShopping);
    waitUntilGone(addedPanel);
  }
}
