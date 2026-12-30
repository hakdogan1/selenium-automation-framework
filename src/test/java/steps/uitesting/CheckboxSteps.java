package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.CheckboxPage;
import steps.TestContext;

public class CheckboxSteps {
  private final CheckboxPage checkboxPage;

  public CheckboxSteps(TestContext context) {
    this.checkboxPage = new CheckboxPage(context.driver());
  }

  @Given("the Checkboxes page is open")
  public void openPage() {
    checkboxPage.open();
  }

  @When("the user checks the box {string}")
  public void check(String name) {
    checkboxPage.setChecked(name, true);
  }

  @When("the user unchecks the box {string}")
  public void uncheck(String name) {
    checkboxPage.setChecked(name, false);
  }

  @Then("the checked boxes are {string}")
  public void checkedBoxesAre(String expected) {
    assertEquals(expected, checkboxPage.checkedSquads(expected));
  }

  @Then("the box {string} is half selected")
  public void boxIsHalfSelected(String name) {
    assertEquals("true", checkboxPage.halfSelected(name, "true"));
    assertFalse(checkboxPage.isChecked(name));
  }

  @Then("the state of the boxes is {string}")
  public void stateIs(String expected) {
    assertEquals(expected, checkboxPage.state(expected));
  }
}
