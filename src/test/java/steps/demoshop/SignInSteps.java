package steps.demoshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.demoshop.SignInPage;
import steps.TestContext;
import utils.ConfigReader;

public class SignInSteps {
  private final SignInPage signInPage;

  public SignInSteps(TestContext context) {
    this.signInPage = new SignInPage(context.driver());
  }

  @Given("the shop Sign In page is open")
  public void openPage() {
    signInPage.open();
  }

  @Given("the customer is signed in")
  public void customerIsSignedIn() {
    signInPage.open();
    signInWithDemoAccount();
    topOfTheShopShows("Demo Customer");
  }

  @When("the customer signs in with the demo account")
  public void signInWithDemoAccount() {
    signInPage.signIn(ConfigReader.get("user"), ConfigReader.get("password"));
  }

  @When("the customer signs in with the password {string}")
  public void signInWithPassword(String password) {
    signInPage.signIn(ConfigReader.get("user"), password);
  }

  @Then("the top of the shop shows {string}")
  public void topOfTheShopShows(String expected) {
    assertEquals(expected, signInPage.customerName(expected));
  }

  @Then("the sign-in error is {string}")
  public void signInErrorIs(String expected) {
    assertEquals(expected, signInPage.errorMessage(expected));
  }
}
