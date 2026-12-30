package steps.demoshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.demoshop.OrdersPage;
import steps.TestContext;

public class OrdersSteps {
  private final OrdersPage ordersPage;

  public OrdersSteps(TestContext context) {
    this.ordersPage = new OrdersPage(context.driver());
  }

  @Given("the Orders page is open")
  public void openPage() {
    ordersPage.open();
  }

  @When("the customer chooses the status {string}")
  public void chooseStatus(String status) {
    ordersPage.chooseStatus(status);
  }

  @When("the customer searches for {string}")
  public void searchFor(String text) {
    ordersPage.searchFor(text);
  }

  @Then("the orders are {string}")
  public void ordersAre(String expected) {
    assertEquals(expected, ordersPage.orderNumbers(expected));
  }

  @Then("the message {string} is shown")
  public void messageIsShown(String expected) {
    assertEquals(expected, ordersPage.message(expected));
  }

  @Then("the list of orders is empty")
  public void listOfOrdersIsEmpty() {
    assertEquals("", ordersPage.orderNumbers(""));
  }
}
