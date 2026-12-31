package steps.apitesting;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;

import api.PracticeApi;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import utils.ConfigReader;

public class UserSteps {
  /** The admin of the practice token. */
  private static final String ADMIN_ID = "u-1000";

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

  @When("the admin changes the role to {string}")
  public void changeRole(String role) {
    context.remember(api.changeRole(userId, role));
  }

  @Then("the answer says that the admin changed the role to {string}")
  public void answerHasTheNewRole(String role) {
    context
        .answer()
        .then()
        .body("id", equalTo(userId))
        .body("role", equalTo(role))
        .body("updatedBy", equalTo(adminEmail()));
  }

  @Then("the API shows the user {string} {string} with the role {string}")
  public void userHasRole(String firstName, String lastName, String role) {
    api.user(userId)
        .then()
        .statusCode(200)
        .body("email", equalTo(email))
        .body("firstName", equalTo(firstName))
        .body("lastName", equalTo(lastName))
        .body("role", equalTo(role));
  }

  @When("the admin deletes the user {string}")
  public void deleteUser(String id) {
    context.remember(api.deleteUser(id));
  }

  @Then("the user {string} still exists")
  public void userExists(String id) {
    api.user(id).then().statusCode(200);
  }

  @When("the admin reads the change log about {string}")
  public void readChangeLog(String action) {
    context.remember(api.changeLog(action));
  }

  @Then("the change log says that the admin added this user")
  public void changeLogHasTheUser() {
    List<Map<String, Object>> lines =
        context.answer().jsonPath().param("email", email).getList("data.findAll { it.details.email == email }");
    assertEquals(1, lines.size());
    Map<String, Object> line = lines.getFirst();
    assertEquals("user.created", line.get("action"));
    assertEquals("user", line.get("entity"));
    assertEquals(userId, "u-" + line.get("entityId"));
    assertEquals(adminEmail(), line.get("changedBy"));
  }

  @When("the tester asks for the change log")
  public void readChangeLogAsTester() {
    context.remember(api.changeLogAsTester());
  }

  private String adminEmail() {
    return api.user(ADMIN_ID).then().statusCode(200).extract().path("email");
  }
}
