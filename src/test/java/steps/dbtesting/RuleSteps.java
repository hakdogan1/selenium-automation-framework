package steps.dbtesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import db.PracticeDatabase;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.postgresql.util.PSQLException;
import utils.ConfigReader;

public class RuleSteps {
  private final PracticeDatabase database = new PracticeDatabase();
  private PSQLException error;
  private List<Map<String, String>> totals;
  private List<Map<String, String>> addressesBefore;
  private List<Map<String, String>> addressesAfter;

  @When("a second user is saved with the email of the API user")
  public void saveSameEmail() {
    error =
        assertThrows(
            PSQLException.class,
            () ->
                database.tryAsWriter(
                    writer ->
                        database.change(
                            writer,
                            "INSERT INTO users (email, first_name, last_name) VALUES (?, 'Sam', 'Tester')",
                            ConfigReader.get("api.user"))));
  }

  @When("an order is saved for the customer {int}, who does not exist")
  public void saveOrderWithoutCustomer(int customer) {
    error =
        assertThrows(
            PSQLException.class,
            () ->
                database.tryAsWriter(
                    writer -> database.change(writer, "INSERT INTO orders (user_id, total) VALUES (?, 10)", customer)));
  }

  @When("the read-only user changes the prices")
  public void changePricesAsReader() {
    // WHERE false: no price changes, even if the database allows it
    error =
        assertThrows(
            PSQLException.class,
            () ->
                database.tryAsReader(
                    reader -> database.change(reader, "UPDATE products SET price = 0 WHERE false")));
  }

  @When("a new user with an address in {string} is saved and deleted again")
  public void saveAndDeleteUser(String city) throws SQLException {
    String email = "db-" + UUID.randomUUID() + "@example.test";
    database.tryAsWriter(
        writer -> {
          String saveUser =
              "INSERT INTO users (email, first_name, last_name) VALUES (?, 'Sam', 'Tester') RETURNING id";
          int userId = Integer.parseInt(database.read(writer, saveUser, email).getFirst().get("id"));
          database.change(
              writer,
              """
              INSERT INTO addresses (user_id, type, street, city, postal_code, country)
              VALUES (?, 'shipping', 'Test Street 1', ?, '10115', 'DE')
              """,
              userId,
              city);

          String readAddresses = "SELECT city FROM addresses WHERE user_id = ?";
          addressesBefore = database.read(writer, readAddresses, userId);
          database.change(writer, "DELETE FROM users WHERE id = ?", userId);
          addressesAfter = database.read(writer, readAddresses, userId);
        });
  }

  @Then("the address in {string} was there before and is deleted too")
  public void addressIsDeleted(String city) {
    assertEquals(List.of(Map.of("city", city)), addressesBefore);
    assertEquals(List.of(), addressesAfter);
  }

  @Then("the database refuses it with the error code {string}")
  public void errorCodeIs(String code) {
    assertEquals(code, error.getSQLState());
  }

  @Then("the broken rule is {string}")
  public void ruleIs(String rule) {
    assertEquals(rule, error.getServerErrorMessage().getConstraint());
  }

  @When("the test adds up the products of the orders {int} to {int}")
  public void addUpProducts(int first, int last) throws SQLException {
    totals =
        database.read(
            """
            SELECT o.id, o.total, SUM(i.quantity * i.unit_price) AS products
            FROM orders o
            LEFT JOIN order_items i ON i.order_id = o.id
            WHERE o.id BETWEEN ? AND ?
            GROUP BY o.id
            ORDER BY o.id
            """,
            first,
            last);
  }

  @Then("all {int} orders have the same total as their products")
  public void totalsAreRight(int count) {
    assertEquals(count, totals.size());
    assertEquals(List.of(), totals.stream().filter(row -> !row.get("total").equals(row.get("products"))).toList());
  }
}
