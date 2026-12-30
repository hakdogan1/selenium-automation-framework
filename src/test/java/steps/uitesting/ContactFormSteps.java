package steps.uitesting;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import java.util.LinkedHashMap;
import java.util.Map;
import pages.uitesting.ContactFormPage;
import steps.TestContext;

public class ContactFormSteps {
  private final ContactFormPage contactFormPage;
  private final Map<String, String> message = new LinkedHashMap<>();

  public ContactFormSteps(TestContext context) {
    this.contactFormPage = new ContactFormPage(context.driver());
  }

  @Given("the Contact Form page is open")
  public void openPage() {
    contactFormPage.open();
  }

  @Given("the contact message is:")
  public void rememberData(Map<String, String> values) {
    message.putAll(values);
  }

  @When("the user sends the contact message")
  public void send() {
    contactFormPage.send(message);
  }

  @When("the user sends the contact message with the email {string}")
  public void sendWithEmail(String email) {
    message.put("Email", email);
    contactFormPage.send(message);
  }
}
