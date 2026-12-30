package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.IframesPage;
import steps.TestContext;

public class IframesSteps {
  private final IframesPage iframesPage;

  public IframesSteps(TestContext context) {
    this.iframesPage = new IframesPage(context.driver());
  }

  @Given("the Iframes page is open")
  public void openPage() {
    iframesPage.open();
  }

  @When("the user types the message {string} in the frame")
  public void typeMessage(String text) {
    iframesPage.typeMessage(text);
  }

  @When("the user presses Enter in the frame")
  public void pressEnter() {
    iframesPage.pressEnter();
  }

  @When("the user clicks Send message in the frame")
  public void clickSend() {
    iframesPage.clickSend();
  }

  @Then("the page got {int} message(s)")
  public void messagesAre(int count) {
    String expected = "Nested frame submissions received by parent: " + count;
    assertEquals(expected, iframesPage.counter(expected));
  }
}
