package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.RadioPage;
import steps.TestContext;

public class RadioSteps {
  private final RadioPage radioPage;

  public RadioSteps(TestContext context) {
    this.radioPage = new RadioPage(context.driver());
  }

  @Given("the Radio Buttons page is open")
  public void openPage() {
    radioPage.open();
  }

  @When("the user clicks the plan {string}")
  public void choose(String plan) {
    radioPage.choose(plan);
  }

  @Then("the page shows the plan {string}")
  public void messageIs(String plan) {
    String expected = "Plan: " + plan;
    assertEquals(expected, radioPage.message(expected));
  }

  @Then("the only selected plan is {string}")
  public void onlySelectedPlanIs(String expected) {
    assertEquals(expected, radioPage.selectedPlans(expected));
  }
}
