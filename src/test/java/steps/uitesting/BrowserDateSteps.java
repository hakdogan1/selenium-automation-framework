package steps.uitesting;

import io.cucumber.java.en.Given;
import steps.TestContext;
import utils.BrowserDate;

public class BrowserDateSteps {
  private final TestContext context;

  public BrowserDateSteps(TestContext context) {
    this.context = context;
  }

  @Given("today is {string} for the browser")
  public void fixDate(String day) {
    BrowserDate.fix(context.driver(), day);
  }
}
