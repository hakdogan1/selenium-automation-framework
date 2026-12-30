package steps.demoshop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.demoshop.CartPage;
import pages.demoshop.CheckoutPage;
import pages.demoshop.OrderConfirmedPage;
import steps.TestContext;

public class CheckoutSteps {
  private final CartPage cartPage;
  private final CheckoutPage checkoutPage;
  private final OrderConfirmedPage orderConfirmedPage;

  public CheckoutSteps(TestContext context) {
    this.cartPage = new CartPage(context.driver());
    this.checkoutPage = new CheckoutPage(context.driver());
    this.orderConfirmedPage = new OrderConfirmedPage(context.driver());
  }

  @When("the customer goes to the checkout")
  public void goToCheckout() {
    cartPage.openCart();
    cartPage.goToCheckout();
  }

  @When("the customer orders with the postcode {string}")
  public void orderWithPostcode(String postcode) {
    checkoutPage.order(postcode);
  }

  @Then("the order number is {string}")
  public void orderNumberIs(String expected) {
    assertEquals(expected, orderConfirmedPage.orderNumber(expected));
  }

  @Then("the order total is {string}")
  public void orderTotalIs(String expected) {
    assertEquals(expected, orderConfirmedPage.total(expected));
  }

  @Then("the postcode error is {string}")
  public void postcodeErrorIs(String expected) {
    assertEquals(expected, checkoutPage.postcodeError(expected));
  }

  @Then("the customer is still on the Checkout page")
  public void customerIsStillOnCheckout() {
    assertTrue(checkoutPage.isOpen(), "The Checkout page is not open");
  }
}
