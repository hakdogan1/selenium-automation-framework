package steps.apitesting;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import api.PracticeApi;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import utils.ConfigReader;

public class ReviewSteps {
  private final PracticeApi api = new PracticeApi();
  private final ApiContext context;
  public ReviewSteps(ApiContext context) {
    this.context = context;
  }

  /** Every customer can review a product only once, so each scenario has a new customer. */
  @Given("the new customer {string} {string} is signed in")
  public void addCustomerAndSignIn(String firstName, String lastName) {
    String email = "api-" + UUID.randomUUID() + "@example.test";
    String password = ConfigReader.get("api.password");
    api.addUserWithPassword(Map.of("email", email, "firstName", firstName, "lastName", lastName, "password", password))
        .then()
        .statusCode(201);
    context.rememberSession(api.signIn(email, password));
  }

  @Given("the customer has a delivered order with {int} piece(s) of {string}")
  public void orderAndDeliver(int quantity, String sku) {
    String orderId =
        api.createOrder(sku, quantity, context.token()).then().statusCode(201).extract().path("orderId");
    for (String status : List.of("paid", "shipped", "delivered")) {
      api.changeOrder(orderId, status).then().statusCode(200);
    }
  }

  @When("the customer reviews {string} with {int} stars and {string}")
  public void review(String sku, int rating, String comment) {
    context.remember(api.addReview(sku, Map.of("rating", rating, "comment", comment), context.token()));
  }

  @Then("the review of {string} has {int} stars and {string}")
  public void answerHasTheReview(String sku, int rating, String comment) {
    context
        .answer()
        .then()
        .body("userId", equalTo(context.userId()))
        .body("sku", equalTo(sku))
        .body("rating", equalTo(rating))
        .body("comment", equalTo(comment));
  }

  @Then("everybody can read this review of {string} by {string}")
  public void reviewIsInTheList(String sku, String firstName) {
    JsonPath review = context.answer().jsonPath();
    context.remember(api.reviews(sku));
    List<Map<String, Object>> reviews = context.answer().path("data");
    assertTrue(
        reviews.contains(
            Map.of(
                "id", review.getInt("id"),
                "firstName", firstName,
                "rating", review.getInt("rating"),
                "comment", review.getString("comment"),
                "createdAt", review.getString("createdAt"))));
  }

  @Then("the average rating is right")
  public void averageIsRight() {
    JsonPath answer = context.answer().jsonPath();
    List<Integer> ratings = answer.getList("data.rating", Integer.class);
    double average = ratings.stream().mapToInt(Integer::intValue).average().orElseThrow();
    assertEquals(average, answer.getDouble("averageRating"), 0.005);
  }

  /** The API deletes only a customer without reviews and orders. */
  @Then("the admin can delete the customer, because no review was saved")
  public void deleteCustomer() {
    api.deleteUser(context.userId()).then().statusCode(204);
  }
}
