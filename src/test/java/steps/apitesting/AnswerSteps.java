package steps.apitesting;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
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

  /** A missing, extra or wrong field fails the test. "product list" is the file schemas/product-list.json. */
  @Then("^the answer has all fields of an? (.+)$")
  public void answerHasAllFields(String name) {
    context.answer().then().body(matchesJsonSchemaInClasspath("schemas/" + name.replace(' ', '-') + ".json"));
  }

  @Then("the error message is {string}")
  public void messageIs(String message) {
    context.answer().then().body("message", equalTo(message));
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
