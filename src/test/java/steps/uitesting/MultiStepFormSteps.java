package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.MultiStepFormPage;
import steps.TestContext;

public class MultiStepFormSteps {
  private final MultiStepFormPage multiStepFormPage;

  public MultiStepFormSteps(TestContext context) {
    this.multiStepFormPage = new MultiStepFormPage(context.driver());
  }

  @Given("the Multi-Step Form page is open")
  public void openPage() {
    multiStepFormPage.open();
  }

  @When("the user enters the name {string} and the email {string}")
  public void enterPerson(String name, String email) {
    multiStepFormPage.enterPerson(name, email);
  }

  @When("the user enters the address {string} and the city {string}")
  public void enterAddress(String address, String city) {
    multiStepFormPage.enterAddress(address, city);
  }

  @When("the user chooses the language {string}")
  public void chooseLanguage(String language) {
    multiStepFormPage.chooseLanguage(language);
  }

  @When("the user clicks Next")
  public void next() {
    multiStepFormPage.next();
  }

  @When("the user clicks Back")
  public void back() {
    multiStepFormPage.back();
  }

  @When("the user submits the steps")
  public void submit() {
    multiStepFormPage.submit();
  }

  @Then("the open step is {string}")
  public void openStepIs(String expected) {
    assertEquals(expected, multiStepFormPage.openStep(expected));
  }

  @Then("the review is {string}")
  public void reviewIs(String expected) {
    assertEquals(expected, multiStepFormPage.review(expected));
  }

  @Then("step 1 still has the name {string} and the email {string}")
  public void stepOneHas(String name, String email) {
    assertEquals(name, multiStepFormPage.firstName(name));
    assertEquals(email, multiStepFormPage.email(email));
  }
}
