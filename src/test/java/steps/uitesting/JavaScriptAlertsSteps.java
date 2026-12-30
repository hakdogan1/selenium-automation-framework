package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.JavaScriptAlertsPage;
import steps.TestContext;

public class JavaScriptAlertsSteps {
  private final JavaScriptAlertsPage javaScriptAlertsPage;

  public JavaScriptAlertsSteps(TestContext context) {
    this.javaScriptAlertsPage = new JavaScriptAlertsPage(context.driver());
  }

  @Given("the JavaScript Alerts page is open")
  public void openPage() {
    javaScriptAlertsPage.open();
  }

  @When("the user opens the simple alert")
  public void openSimpleAlert() {
    javaScriptAlertsPage.openSimpleAlert();
  }

  @When("the user opens the question")
  public void openQuestion() {
    javaScriptAlertsPage.openQuestion();
  }

  @When("the user opens the window that needs a text")
  public void openRequiredText() {
    javaScriptAlertsPage.openRequiredText();
  }

  @When("the user accepts the window")
  public void accept() {
    javaScriptAlertsPage.accept();
  }

  @When("the user cancels the window")
  public void cancel() {
    javaScriptAlertsPage.cancel();
  }

  @When("the user sends the text {string}")
  public void send(String text) {
    javaScriptAlertsPage.send(text);
  }

  @Then("the window says {string}")
  public void windowSays(String expected) {
    assertEquals(expected, javaScriptAlertsPage.alertText());
  }

  @Then("the page shows the action {string}")
  public void actionIs(String action) {
    String expected = "Action: " + action;
    assertEquals(expected, javaScriptAlertsPage.action(expected));
  }

  @Then("the page shows the text {string}")
  public void sentTextIs(String text) {
    String expected = "Prompt value: " + text;
    assertEquals(expected, javaScriptAlertsPage.sentText(expected));
  }
}
