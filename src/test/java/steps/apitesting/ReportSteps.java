package steps.apitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import api.PracticeApi;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.Duration;
import org.openqa.selenium.support.ui.FluentWait;

public class ReportSteps {
  private final PracticeApi api = new PracticeApi();
  private final ApiContext context;
  private String jobId;

  public ReportSteps(ApiContext context) {
    this.context = context;
  }

  @When("the tester starts a report")
  public void startReport() {
    context.remember(api.startReport());
    jobId = context.answer().path("jobId");
  }

  /** The API needs about 2 seconds to make the file. */
  @When("the report is ready")
  public void waitForReport() {
    new FluentWait<>(api)
        .withTimeout(Duration.ofSeconds(10))
        .pollingEvery(Duration.ofMillis(250))
        .until(practice -> practice.report(jobId).then().statusCode(200).extract().path("status").equals("ready"));
  }

  @When("the tester downloads the report")
  public void downloadReport() {
    context.remember(api.reportFile(jobId));
  }

  @Then("the file is a CSV file with the header {string} and at least one order")
  public void fileHasOrders(String header) {
    assertTrue(context.answer().contentType().contains("text/csv"));
    String[] lines = context.answer().asString().split("\n");
    assertEquals(header, lines[0]);
    assertTrue(lines[1].matches("ord-\\d+,.*"), lines[1]);
  }
}
