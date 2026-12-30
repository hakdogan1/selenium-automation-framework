package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import java.util.Map;
import pages.uitesting.FormResult;
import pages.uitesting.ValidationErrorsPage;
import steps.TestContext;

public class ValidationErrorsSteps {
  private final ValidationErrorsPage validationErrorsPage;
  private final FormResult result;

  public ValidationErrorsSteps(TestContext context) {
    this.validationErrorsPage = new ValidationErrorsPage(context.driver());
    this.result = new FormResult(context.driver());
  }

  @Given("the Validation Errors page is open")
  public void openPage() {
    validationErrorsPage.open();
  }

  @Then("every button shows its own error:")
  public void everyButtonShowsItsError(Map<String, String> buttons) {
    buttons.forEach(
        (button, error) -> {
          validationErrorsPage.clickButton(button);
          assertEquals("error", result.state("error"));
          assertEquals(error, result.message(error));
          assertEquals(error, result.errors(error));
        });
  }
}
