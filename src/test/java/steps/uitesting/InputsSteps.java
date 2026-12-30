package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.InputsPage;
import steps.TestContext;
import utils.ConfigReader;

public class InputsSteps {
  private final InputsPage inputsPage;

  public InputsSteps(TestContext context) {
    this.inputsPage = new InputsPage(context.driver());
  }

  @Given("the user opens the home page and clicks UI Testing and Inputs")
  public void openFromHomePage() {
    inputsPage.openFromHomePage();
  }

  @When("the user enters the email and password of the demo account")
  public void enterDemoAccount() {
    inputsPage.enter(ConfigReader.get("user"), ConfigReader.get("password"));
  }

  @When("the user enters the email of the demo account and the password {string}")
  public void enterPassword(String password) {
    inputsPage.enter(ConfigReader.get("user"), password);
  }

  @When("the user enters the email {string} and the password of the demo account")
  public void enterEmail(String email) {
    inputsPage.enter(email, ConfigReader.get("password"));
  }

  @When("the user clicks Sign in")
  public void signIn() {
    inputsPage.signIn();
  }

  @Then("the page welcomes the demo account")
  public void pageWelcomesUser() {
    String expected = "Login successful — welcome, " + ConfigReader.get("user") + " .";
    assertEquals(expected, inputsPage.message(expected));
  }

  @Then("the sign-in message is {string}")
  public void messageIs(String expected) {
    assertEquals(expected, inputsPage.message(expected));
  }

  @Then("the error under the email is {string}")
  public void emailErrorIs(String expected) {
    assertEquals(expected, inputsPage.emailError(expected));
  }
}
