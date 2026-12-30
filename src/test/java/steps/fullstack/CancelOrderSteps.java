package steps.fullstack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import api.PracticeApi;
import db.PracticeDatabase;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import pages.fullstack.CancelOrderPage;
import steps.TestContext;

/** The customer uses the page. Then the test asks the API and reads the database itself. */
public class CancelOrderSteps {
  private final PracticeApi api = new PracticeApi();
  private final PracticeDatabase database = new PracticeDatabase();
  private final CancelOrderPage cancelOrderPage;

  public CancelOrderSteps(TestContext context) {
    this.cancelOrderPage = new CancelOrderPage(context.driver());
  }

  @Given("the Cancel Order page is open")
  public void openPage() {
    cancelOrderPage.open();
  }

  @When("the customer {string} orders {int} pieces of {string} on the page")
  public void createOrder(String customer, int quantity, String product) {
    cancelOrderPage.createOrder(customer, quantity, product);
  }

  @When("the customer cancels the order on the page")
  public void cancelOrder() {
    cancelOrderPage.cancelOrder();
  }

  @Then("the page says {string} with the refund {string}")
  public void pageSays(String message, String refund) {
    assertEquals(message, cancelOrderPage.message(message));
    assertEquals(refund, cancelOrderPage.refund(refund));
  }

  @Then("the API shows the order as {string} and the payment of {double} as {string}")
  public void apiShows(String status, double amount, String payment) {
    var order = api.order(cancelOrderPage.orderId()).then().statusCode(200).extract().jsonPath();
    assertEquals(status, order.getString("status"));
    assertEquals(amount, order.getDouble("payments[0].amount"));
    assertEquals(payment, order.getString("payments[0].status"));
  }

  @Then("the database has exactly this cancelled order:")
  public void databaseHas(List<Map<String, String>> expected) throws SQLException {
    // came_back: how many pieces went back to the stock. The API writes the stock before and after the cancel to audit_log
    List<Map<String, String>> rows =
        database.read(
            """
            SELECT o.status, y.status AS payment, y.amount,
                   (l.details -> p.sku ->> 'after')::int - (l.details -> p.sku ->> 'before')::int AS came_back
            FROM orders o
            JOIN payments y ON y.order_id = o.id
            JOIN order_items i ON i.order_id = o.id
            JOIN products p ON p.id = i.product_id
            JOIN audit_log l ON l.entity_id = o.id AND l.action = 'order.cancelled'
            WHERE o.id = ?
            """,
            Integer.parseInt(cancelOrderPage.orderId().replace("ord-", "")));
    assertEquals(expected, rows);
  }

  @Then("the cancel button is off and says {string}")
  public void cancelButtonIsOff(String text) {
    assertEquals(text, cancelOrderPage.cancelButtonText(text));
    assertFalse(cancelOrderPage.cancelButtonIsOn());
  }

  @When("the customer reads the API and the database on the page and decides {string}")
  public void decide(String answer) {
    cancelOrderPage.readApiAndDatabase();
    cancelOrderPage.decide(answer);
  }

  @Then("the page says {string}")
  public void resultIs(String expected) {
    assertEquals(expected, cancelOrderPage.result(expected));
  }
}
