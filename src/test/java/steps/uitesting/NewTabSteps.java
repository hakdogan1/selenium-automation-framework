package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.NewTabPage;
import steps.TestContext;

public class NewTabSteps {
  private final NewTabPage newTabPage;

  public NewTabSteps(TestContext context) {
    this.newTabPage = new NewTabPage(context.driver());
  }

  @Given("the New Tab page is open")
  public void openPage() {
    newTabPage.open();
  }

  @When("the user opens the page in a new tab")
  public void openNewTab() {
    newTabPage.openNewTab();
  }

  @When("the user clicks {string} in the new tab")
  public void clickLink(String text) {
    newTabPage.clickLink(text);
  }

  @Then("the address of the tab ends with {string}")
  public void addressIs(String end) {
    newTabPage.waitForAddress(end);
  }

  @Then("the title of the tab is {string}")
  public void titleIs(String expected) {
    assertEquals(expected, newTabPage.title(expected));
  }

  @Then("the title of the first tab is still {string}")
  public void titleOfFirstTabIs(String expected) {
    newTabPage.goToFirstTab();
    assertEquals(expected, newTabPage.title(expected));
  }
}
