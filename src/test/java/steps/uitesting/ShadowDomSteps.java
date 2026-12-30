package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.ShadowDomPage;
import steps.TestContext;

public class ShadowDomSteps {
  private final ShadowDomPage shadowDomPage;

  public ShadowDomSteps(TestContext context) {
    this.shadowDomPage = new ShadowDomPage(context.driver());
  }

  @Given("the Shadow DOM page is open")
  public void openPage() {
    shadowDomPage.open();
  }

  @When("the user clicks the button in the shadow DOM {int} times")
  public void clickButton(int times) {
    for (int i = 0; i < times; i++) {
      shadowDomPage.clickButton();
    }
  }

  @Then("the counter in the shadow DOM is {int}")
  public void counterIs(int count) {
    assertEquals("count: " + count, shadowDomPage.counter());
  }
}
