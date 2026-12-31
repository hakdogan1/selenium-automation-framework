package steps.apitesting;

import static org.hamcrest.Matchers.equalTo;

import api.PracticeApi;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import utils.ConfigReader;

public class SessionSteps {
  private final PracticeApi api = new PracticeApi();
  private final ApiContext context;

  public SessionSteps(ApiContext context) {
    this.context = context;
  }

  @Given("the API user is signed in")
  @When("the API user signs in")
  public void signIn() {
    signInWith(ConfigReader.get("api.password"));
  }

  @When("the API user signs in with the password {string}")
  public void signInWith(String password) {
    context.remember(api.signIn(ConfigReader.get("api.user"), password));
    context.rememberSession(context.answer());
  }

  @Then("the token opens the profile of the user")
  public void tokenOpensProfile() {
    Response session = context.answer();
    String userId = session.path("userId");
    api.user(userId, session.path("token"))
        .then()
        .statusCode(200)
        .body("id", equalTo(userId))
        .body("email", equalTo(ConfigReader.get("api.user")));
  }

  @When("the user signs out")
  public void signOut() {
    context.remember(api.signOut(context.token()));
  }

  @Then("the token does not open the profile any more")
  public void tokenDoesNotOpenProfile() {
    api.user(context.userId(), context.token()).then().statusCode(401).body("error", equalTo("unauthorized"));
  }
}
