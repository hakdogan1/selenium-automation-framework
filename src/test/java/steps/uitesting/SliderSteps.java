package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Keys;
import pages.uitesting.SliderPage;
import steps.TestContext;

public class SliderSteps {
  private final SliderPage sliderPage;

  public SliderSteps(TestContext context) {
    this.sliderPage = new SliderPage(context.driver());
  }

  @Given("the Slider page is open")
  public void openPage() {
    sliderPage.open();
  }

  @Given("every planted bug is off")
  public void turnAllBugsOff() {
    sliderPage.turnOnOnly("");
  }

  @Given("only the planted bug {string} is on")
  public void turnOnOnly(String bug) {
    sliderPage.turnOnOnly(bug);
  }

  @Given("the user sets the value to {int}")
  public void setValue(int value) {
    sliderPage.setValue(value);
    sliderIsAt(value);
  }

  @When("the user presses the right arrow {int} time(s) on the slider")
  public void pressRight(int times) {
    sliderPage.press(Keys.ARROW_RIGHT, times);
  }

  @When("the user presses the left arrow {int} time(s) on the slider")
  public void pressLeft(int times) {
    sliderPage.press(Keys.ARROW_LEFT, times);
  }

  @When("the user drags the slider to the right end")
  public void dragToEnd() {
    sliderPage.dragToEnd();
  }

  @Then("the slider is at {int}")
  public void sliderIsAt(int value) {
    String expected = String.valueOf(value);
    assertEquals(expected, sliderPage.value(expected));
  }

  @Then("the submitted value is {int}")
  public void submittedValueIs(int value) {
    String expected = String.valueOf(value);
    assertEquals(expected, sliderPage.submittedValue(expected));
  }

  @Then("the last interaction is {string}")
  public void lastInteractionIs(String expected) {
    assertEquals(expected, sliderPage.lastInteraction(expected));
  }

  @Then("the newest input event is {string}")
  public void newestInputEventIs(String expected) {
    assertEquals(expected, sliderPage.newestInputEvent(expected));
  }
}
