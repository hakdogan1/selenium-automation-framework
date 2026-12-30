package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.DateRangePage;
import steps.TestContext;

public class DateRangeSteps {
  private final DateRangePage dateRangePage;

  public DateRangeSteps(TestContext context) {
    this.dateRangePage = new DateRangePage(context.driver());
  }

  @Given("the Date Range Picker page is open")
  public void openPage() {
    dateRangePage.open();
  }

  @When("the user changes the times to {string} and {string}")
  public void changeTimes(String start, String end) {
    dateRangePage.changeTimes(start, end);
  }

  @When("the user opens the range calendar")
  public void openCalendar() {
    dateRangePage.openCalendar();
  }

  @When("the user closes the range calendar")
  public void closeCalendar() {
    dateRangePage.closeCalendar();
  }

  @When("the user picks day {int} of the range")
  public void pick(int day) {
    dateRangePage.pick(day);
  }

  @Then("the range is {string}")
  public void rangeIs(String expected) {
    assertEquals(expected, dateRangePage.range(expected));
  }

  @Then("the range calendar is closed")
  public void calendarIsClosed() {
    dateRangePage.waitUntilCalendarIsClosed();
  }
}
