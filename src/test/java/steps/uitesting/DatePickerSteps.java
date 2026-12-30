package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.uitesting.DatePickerPage;
import steps.TestContext;

public class DatePickerSteps {
  private final DatePickerPage datePickerPage;

  public DatePickerSteps(TestContext context) {
    this.datePickerPage = new DatePickerPage(context.driver());
  }

  @Given("the Date Picker page is open")
  public void openPage() {
    datePickerPage.open();
  }

  @When("the user changes the time to {string}")
  public void changeTime(String time) {
    datePickerPage.changeTime(time);
  }

  @When("the user opens the calendar")
  public void openCalendar() {
    datePickerPage.openCalendar();
  }

  @When("the user closes the calendar")
  public void closeCalendar() {
    datePickerPage.closeCalendar();
  }

  @When("the user picks day {int}")
  public void pick(int day) {
    datePickerPage.pick(day);
  }

  @Then("the date field is {string}")
  public void dateIs(String expected) {
    assertEquals(expected, datePickerPage.date(expected));
  }

  @Then("the calendar is closed")
  public void calendarIsClosed() {
    datePickerPage.waitUntilCalendarIsClosed();
  }
}
