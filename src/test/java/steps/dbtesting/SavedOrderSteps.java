package steps.dbtesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import api.PracticeApi;
import db.PracticeDatabase;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import steps.apitesting.ApiContext;

/** The API creates the order. The test reads the tables itself. */
public class SavedOrderSteps {
  private final PracticeApi api = new PracticeApi();
  private final PracticeDatabase database = new PracticeDatabase();
  private final ApiContext context;
  private List<Map<String, String>> ordersBefore;
  private List<Map<String, String>> stockBefore;

  public SavedOrderSteps(ApiContext context) {
    this.context = context;
  }

  @Given("the test knows the orders of customer {int} and the stock of {string}")
  public void rememberOrdersAndStock(int customer, String sku) throws SQLException {
    ordersBefore = orders(customer);
    stockBefore = stock(sku);
    assertEquals(1, stockBefore.size(), "This product does not exist: " + sku);
  }

  @Given("the test knows the stock of {string} in the database")
  public void rememberStock(String sku) throws SQLException {
    stockBefore = stock(sku);
    assertEquals(1, stockBefore.size(), "This product does not exist: " + sku);
  }

  @When("customer {int} orders {int} piece of {string} and {int} pieces of {string}")
  public void orderTwoProducts(int customer, int quantity1, String sku1, int quantity2, String sku2) {
    context.remember(
        api.createOrder(
            "u-" + customer,
            List.of(Map.of("sku", sku1, "quantity", quantity1), Map.of("sku", sku2, "quantity", quantity2))));
  }

  @Then("the database has exactly this order:")
  public void orderIsSaved(List<Map<String, String>> expected) throws SQLException {
    String orderId = context.answer().path("orderId");
    List<Map<String, String>> rows =
        database.read(
            """
            SELECT o.status, o.total, p.sku, i.quantity, i.unit_price, y.amount, y.method, y.status AS payment
            FROM orders o
            JOIN order_items i ON i.order_id = o.id
            JOIN products p ON p.id = i.product_id
            JOIN payments y ON y.order_id = o.id
            WHERE o.id = ?
            """,
            Integer.parseInt(orderId.replace("ord-", "")));
    assertEquals(expected, rows);
  }

  @Then("customer {int} has the same orders and the stock of {string} is the same")
  public void nothingChanged(int customer, String sku) throws SQLException {
    assertEquals(ordersBefore, orders(customer));
    assertEquals(stockBefore, stock(sku));
  }

  @Then("the database has {int} pieces of {string} less than before")
  public void stockIsLess(int quantity, String sku) throws SQLException {
    int before = Integer.parseInt(stockBefore.getFirst().get("stock"));
    assertEquals(List.of(Map.of("stock", String.valueOf(before - quantity))), stock(sku));
  }

  @Then("the database has the same stock of {string} as before")
  public void stockIsTheSame(String sku) throws SQLException {
    assertEquals(stockBefore, stock(sku));
  }

  private List<Map<String, String>> orders(int customer) throws SQLException {
    return database.read("SELECT id, status, total FROM orders WHERE user_id = ? ORDER BY id", customer);
  }

  private List<Map<String, String>> stock(String sku) throws SQLException {
    return database.read("SELECT stock FROM products WHERE sku = ?", sku);
  }
}
