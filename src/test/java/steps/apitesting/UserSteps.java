package steps.apitesting;

import static org.hamcrest.Matchers.equalTo;

import api.PracticeApi;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Map;
import java.util.UUID;
import utils.ConfigReader;

public class UserSteps {
  private final PracticeApi api = new PracticeApi();
  private final ApiContext context;
  // A new email for each run, so two runs never meet
  private final String email = "api-" + UUID.randomUUID() + "@example.test";
  private String userId;

  public UserSteps(ApiContext context) {
    this.context = context;
  }

  @When("the admin adds the user {string} {string}")
  public void addUser(String firstName, String lastName) {
    context.remember(api.addUser(Map.of("email", email, "firstName", firstName, "lastName", lastName)));
    userId = context.answer().path("id");
  }

  @When("the admin adds a user with the email of the API user")
  public void addUserWithSameEmail() {
    context.remember(
        api.addUser(Map.of("email", ConfigReader.get("api.user"), "firstName", "Sam", "lastName", "Tester")));
  }

  @When("the admin changes the last name to {string}")
  public void changeLastName(String lastName) {
    context.remember(api.changeUser(userId, Map.of("lastName", lastName)));
  }

  @When("the admin deletes the user")
  public void deleteUser() {
    context.remember(api.deleteUser(userId));
  }

  @When("the user asks for the list of all users")
  public void askForAllUsers() {
    context.remember(api.allUsers(context.answer().path("token")));
  }

  @Then("the API shows the active customer {string} {string}")
  public void userIs(String firstName, String lastName) {
    api.user(userId)
        .then()
        .statusCode(200)
        .body("email", equalTo(email))
        .body("firstName", equalTo(firstName))
        .body("lastName", equalTo(lastName))
        .body("role", equalTo("customer"))
        .body("isActive", equalTo(true));
  }

  @Then("the user does not exist any more")
  public void userIsGone() {
    api.user(userId).then().statusCode(404);
  }
}
