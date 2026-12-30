package steps.uitesting;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import java.util.LinkedHashMap;
import java.util.Map;
import pages.uitesting.PaymentFormPage;
import steps.TestContext;

public class PaymentFormSteps {
  private final PaymentFormPage paymentFormPage;
  private final Map<String, String> card = new LinkedHashMap<>();

  public PaymentFormSteps(TestContext context) {
    this.paymentFormPage = new PaymentFormPage(context.driver());
  }

  @Given("the Payment Form page is open")
  public void openPage() {
    paymentFormPage.open();
  }

  @Given("the test card is:")
  public void rememberData(Map<String, String> values) {
    card.putAll(values);
  }

  @When("the user pays with the test card")
  public void pay() {
    paymentFormPage.send(card);
  }

  @When("the user pays with the card number {string}")
  public void payWithCardNumber(String number) {
    card.put("Card Number", number);
    paymentFormPage.send(card);
  }

  @When("the user pays with the expiry date {string}")
  public void payWithExpiryDate(String date) {
    card.put("Expiry Date", date);
    paymentFormPage.send(card);
  }
}
