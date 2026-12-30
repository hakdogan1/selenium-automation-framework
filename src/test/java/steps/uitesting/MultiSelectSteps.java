package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.MultiSelectPage;
import steps.TestContext;

public class MultiSelectSteps {
  private final MultiSelectPage multiSelectPage;

  public MultiSelectSteps(TestContext context) {
    this.multiSelectPage = new MultiSelectPage(context.driver());
  }

  @Given("the Multi Select page is open")
  public void openPage() {
    multiSelectPage.open();
  }

  @When("the user picks the skill {string}")
  public void pick(String skill) {
    multiSelectPage.pick(skill);
  }

  @When("the user removes the skill {string}")
  public void remove(String skill) {
    multiSelectPage.remove(skill);
  }

  @Then("no skill is picked")
  public void nothingIsPicked() {
    multiSelectPage.waitUntilNothingIsPicked();
  }

  @Then("the skills box says {string}")
  public void messageIs(String expected) {
    assertEquals(expected, multiSelectPage.message(expected));
  }

  @Then("the picked skills are {string}")
  public void pickedSkillsAre(String expected) {
    assertEquals(expected, multiSelectPage.picked(expected));
  }

  @Then("the message about no skills is gone")
  public void messageIsGone() {
    multiSelectPage.waitUntilMessageIsGone();
  }
}
