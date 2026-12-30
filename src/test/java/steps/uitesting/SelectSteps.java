package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.SelectPage;
import steps.TestContext;

public class SelectSteps {
  private final SelectPage selectPage;

  public SelectSteps(TestContext context) {
    this.selectPage = new SelectPage(context.driver());
  }

  @Given("the Select page is open")
  public void openPage() {
    selectPage.open();
  }

  @When("the user selects the tool {string}")
  public void select(String tool) {
    selectPage.select(tool);
  }

  @Then("the page shows the tool {string}")
  public void toolIs(String tool) {
    String expected = "Tool: " + tool;
    assertEquals(expected, selectPage.summary(expected));
  }
}
