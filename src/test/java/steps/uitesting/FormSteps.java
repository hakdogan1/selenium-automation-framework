package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Then;
import java.util.List;
import pages.uitesting.FormResult;
import steps.TestContext;

/** The checks that all forms share. */
public class FormSteps {
  private final FormResult result;

  public FormSteps(TestContext context) {
    this.result = new FormResult(context.driver());
  }

  @Then("the form is accepted")
  public void formIsAccepted() {
    assertEquals("success", result.state("success"));
    assertEquals("", result.errors(""));
  }

  @Then("the form says {string}")
  public void formSays(String expected) {
    assertEquals(expected, result.message(expected));
  }

  @Then("the only error of the form is {string}")
  public void onlyErrorIs(String expected) {
    errorsAre(List.of(expected));
  }

  @Then("the errors of the form are:")
  public void errorsAre(List<String> errors) {
    String expected = String.join(", ", errors);
    assertEquals("error", result.state("error"));
    assertEquals(expected, result.errors(expected));
  }
}
