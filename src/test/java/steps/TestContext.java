package steps;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.log.LogLevel;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.Script;
import utils.DriverFactory;

/** One new browser for each scenario that needs one. All step classes of the scenario share it. */
public class TestContext {
  private RemoteWebDriver driver;
  private boolean localApi = false;
  private final List<String> browserErrors = new CopyOnWriteArrayList<>();

  /** Starts the browser the first time. API and database scenarios never start one. */
  public WebDriver driver() {
    if (driver == null) {
      driver = localApi ? DriverFactory.createWithLocalApi() : DriverFactory.create();
      recordBrowserErrors();
    }
    return driver;
  }

  /** For the Full Stack scenarios. Call it before the browser starts. */
  public void useLocalApi() {
    localApi = true;
  }

  public boolean hasBrowser() {
    return driver != null;
  }

  private void recordBrowserErrors() {
    // WebDriver BiDi: the browser tells the test about errors when they happen
    Script script = driver.script();
    script.addJavaScriptErrorHandler(error -> browserErrors.add("JavaScript: " + error.getText()));
    script.addConsoleMessageHandler(
        message -> {
          if (message.getLevel() == LogLevel.ERROR) browserErrors.add("Console: " + message.getText());
        });
  }

  /** Errors of the page in this scenario. */
  public List<String> browserErrors() {
    return browserErrors;
  }
}
