package steps.uitesting;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import java.util.LinkedHashMap;
import java.util.Map;
import pages.uitesting.CheckoutFormPage;
import steps.TestContext;

public class CheckoutFormSteps {
  private final CheckoutFormPage checkoutFormPage;
  private final Map<String, String> order = new LinkedHashMap<>();

  public CheckoutFormSteps(TestContext context) {
    this.checkoutFormPage = new CheckoutFormPage(context.driver());
  }

  @Given("the Checkout Form page is open")
  public void openPage() {
    checkoutFormPage.open();
  }

  @Given("the order is:")
  public void rememberData(Map<String, String> values) {
    order.putAll(values);
  }

  @When("the user submits the order")
  public void submitOrder() {
    checkoutFormPage.send(order);
  }

  @When("the user submits the order with the payment method {string}")
  public void submitOrderWithPaymentMethod(String method) {
    order.put("Payment Method", method);
    checkoutFormPage.send(order);
  }
}
