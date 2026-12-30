package steps.apitesting;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import api.PracticeApi;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;

public class OrderSteps {
  private final PracticeApi api = new PracticeApi();
  private final ApiContext context;
  private int stockBefore;
  private String orderId;

  public OrderSteps(ApiContext context) {
    this.context = context;
  }

  @Given("the shop has less than {int} pieces of {string}")
  public void stockIsLessThan(int quantity, String sku) {
    stockBefore = api.stock(sku);
    assertTrue(stockBefore < quantity, "The shop has " + stockBefore + " pieces of " + sku);
  }

  @Given("the test knows the stock of {string}")
  public void rememberStock(String sku) {
    stockBefore = api.stock(sku);
  }

  @When("the user orders {int} pieces of {string}")
  public void order(int quantity, String sku) {
    context.remember(api.createOrder(sku, quantity));
  }

  @Then("the answer has all fields of an order")
  public void answerHasTheFormOfAnOrder() {
    context.answer().then().body(matchesJsonSchemaInClasspath("schemas/order.json"));
  }

  @Then("the order has {int} pieces of {string} for {double} each")
  public void orderHasProduct(int quantity, String sku, double price) {
    JsonPath order = context.answer().jsonPath();
    assertEquals(1, order.getList("items").size());
    assertEquals(sku, order.getString("items[0].sku"));
    assertEquals(quantity, order.getInt("items[0].quantity"));
    assertEquals(price, order.getDouble("items[0].unitPrice"));
    assertEquals(quantity * price, order.getDouble("items[0].lineTotal"));
  }

  @Then("the total and the payment are {double}")
  public void totalIs(double total) {
    JsonPath order = context.answer().jsonPath();
    assertEquals(total, order.getDouble("total"));
    assertEquals(total, order.getDouble("payments[0].amount"));
    assertEquals("created", order.getString("status"));
    assertEquals(1, order.getList("payments").size());
    assertEquals("visa", order.getString("payments[0].method"));
    assertEquals("authorized", order.getString("payments[0].status"));
  }

  @Then("the same order is saved")
  public void orderIsSaved() {
    Object order = context.answer().path("$");
    api.order(context.answer().path("orderId")).then().statusCode(200).body("$", equalTo(order));
  }

  @Then("the shop has the same number of {string} as before")
  public void stockIsTheSame(String sku) {
    assertEquals(stockBefore, api.stock(sku));
  }

  @When("the user cancels the order")
  public void cancel() {
    orderId = context.answer().path("orderId");
    context.remember(api.cancelOrder(orderId));
  }

  @Then("the API shows the order as {string} and the payment as {string}")
  public void orderIs(String status, String payment) {
    api.order(orderId)
        .then()
        .statusCode(200)
        .body("orderId", equalTo(orderId))
        .body("status", equalTo(status))
        .body("payments[0].status", equalTo(payment));
  }

  @Then("the shop has {int} pieces of {string} less than before")
  public void stockIsLess(int quantity, String sku) {
    assertEquals(stockBefore - quantity, api.stock(sku));
  }

  @Then("the answer says how many pieces the shop has")
  public void answerHasTheStock() {
    context.answer().then().body("details.available", equalTo(stockBefore));
  }
}
