package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import steps.TestContext;

public class Hooks {
  private static volatile boolean scenarioStarted = false;
  private final TestContext context;

  public Hooks(TestContext context) {
    this.context = context;
  }

  @Before
  public void rememberStart() {
    scenarioStarted = true;
  }

  /** A wrong tag runs nothing. That must not look like a green run. */
  @AfterAll
  public static void checkThatSomethingRan() {
    if (!scenarioStarted) {
      throw new IllegalStateException("No scenario ran. Check the tag.");
    }
  }

  /** Adds a screenshot and the errors of the page to the report when the scenario failed, then closes the browser. */
  @After
  public void closeBrowser(Scenario scenario) {
    if (!context.hasBrowser()) {
      return;
    }
    try {
      if (scenario.isFailed()) {
        closeOpenAlerts(context.driver());
        byte[] image = ((TakesScreenshot) context.driver()).getScreenshotAs(OutputType.BYTES);
        scenario.attach(image, "image/png", "Failed page");
        if (!context.browserErrors().isEmpty()) {
          scenario.attach(String.join("\n", context.browserErrors()), "text/plain", "Browser errors");
        }
      }
    } finally {
      context.driver().quit();
    }
  }

  /** Selenium cannot take a screenshot while an alert is open. */
  private void closeOpenAlerts(WebDriver driver) {
    try {
      while (true) {
        driver.switchTo().alert().dismiss();
      }
    } catch (NoAlertPresentException e) {
      // No alert is open
    }
  }
}
