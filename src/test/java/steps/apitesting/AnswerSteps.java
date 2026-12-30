package steps.apitesting;

import static org.hamcrest.Matchers.equalTo;

import io.cucumber.java.en.Then;

/** Checks that every API feature can use. */
public class AnswerSteps {
  private final ApiContext context;

  public AnswerSteps(ApiContext context) {
    this.context = context;
  }

  @Then("the API answers with the status {int}")
  public void statusIs(int status) {
    context.answer().then().statusCode(status);
  }

  @Then("the error is {string}")
  public void errorIs(String error) {
    context.answer().then().body("error", equalTo(error));
  }

  @Then("the answer has no {string}")
  public void answerHasNo(String field) {
    context.answer().then().body("containsKey('" + field + "')", equalTo(false));
  }
}
