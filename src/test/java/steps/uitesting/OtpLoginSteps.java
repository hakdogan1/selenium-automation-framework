package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.OtpLoginPage;
import steps.TestContext;

public class OtpLoginSteps {
  private final OtpLoginPage otpLoginPage;

  public OtpLoginSteps(TestContext context) {
    this.otpLoginPage = new OtpLoginPage(context.driver());
  }

  @Given("the OTP Login page is open")
  public void openPage() {
    otpLoginPage.open();
  }

  @Given("the user {string} asks for a code")
  public void askForCode(String user) {
    otpLoginPage.askForCode(user);
  }

  @When("the user types the code {string}")
  public void typeCode(String code) {
    otpLoginPage.typeCode(code);
  }

  @When("the user pastes the code {string} into the first box")
  public void pasteCode(String code) {
    otpLoginPage.pasteCode(code);
  }

  @When("the user clicks Verify OTP")
  public void verify() {
    otpLoginPage.verify();
  }

  @Then("the six boxes have the digits {string}")
  public void boxesHaveDigits(String expected) {
    assertEquals(expected, otpLoginPage.digits(expected));
  }

  @Then("the sign-in with the code is successful")
  public void signInIsSuccessful() {
    assertEquals("success", otpLoginPage.state("success"));
  }

  @Then("the sign-in with the code is refused")
  public void signInIsRefused() {
    assertEquals("error", otpLoginPage.state("error"));
  }

  @Then("the OTP message is {string}")
  public void messageIs(String expected) {
    assertEquals(expected, otpLoginPage.message(expected));
  }
}
