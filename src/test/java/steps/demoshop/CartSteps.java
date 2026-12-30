package steps.demoshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.demoshop.CartPage;
import pages.demoshop.CatalogPage;
import steps.TestContext;

public class CartSteps {
  private final CatalogPage catalogPage;
  private final CartPage cartPage;

  public CartSteps(TestContext context) {
    this.catalogPage = new CatalogPage(context.driver());
    this.cartPage = new CartPage(context.driver());
  }

  @Given("the shop is open")
  public void openShop() {
    catalogPage.open();
  }

  @When("the customer adds {string} to the cart")
  public void addProduct(String product) {
    catalogPage.addToCart(product);
  }

  @When("the customer adds {string} in size {string} to the cart")
  public void addProductWithSize(String product, String size) {
    catalogPage.addToCart(product, size);
  }

  @When("the customer opens the cart")
  public void openCart() {
    catalogPage.openCart();
  }

  @When("the customer uses the promo code {string}")
  public void usePromoCode(String code) {
    cartPage.usePromoCode(code);
  }

  @Then("the cart has {string}")
  public void cartHas(String expected) {
    assertEquals(expected, cartPage.products(expected));
  }

  @Then("the subtotal is {string}")
  public void subtotalIs(String expected) {
    assertEquals(expected, cartPage.subtotal(expected));
  }

  @Then("the promo code message is {string}")
  public void promoMessageIs(String expected) {
    assertEquals(expected, cartPage.promoMessage(expected));
  }
}
