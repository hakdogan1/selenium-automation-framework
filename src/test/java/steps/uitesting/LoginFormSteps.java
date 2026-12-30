package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.LoginFormPage;
import steps.TestContext;
import utils.ConfigReader;

public class LoginFormSteps {
  private final LoginFormPage loginFormPage;

  public LoginFormSteps(TestContext context) {
    this.loginFormPage = new LoginFormPage(context.driver());
  }

  @Given("the Login Form page is open")
  public void openPage() {
    loginFormPage.open();
  }

  @When("the user signs in with the demo account")
  public void signInWithDemoAccount() {
    loginFormPage.signIn(ConfigReader.get("user"), ConfigReader.get("password"));
  }

  @When("the user signs in with the password {string}")
  public void signInWithPassword(String password) {
    loginFormPage.signIn(ConfigReader.get("user"), password);
  }

  @Then("the success message has the email of the demo account")
  public void successMessageIsShown() {
    String expected = "Login success for " + ConfigReader.get("user") + ".";
    assertEquals(expected, loginFormPage.message(expected));
  }

  @Then("the error {string} is shown")
  public void errorIsShown(String expected) {
    assertEquals(expected, loginFormPage.errorMessage(expected));
  }
}
