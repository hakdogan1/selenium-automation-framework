package utils;

import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

/** The only place that starts a browser. */
public final class DriverFactory {
  private DriverFactory() {}

  public static RemoteWebDriver create() {
    return new ChromeDriver(options());
  }

  /** The website in this browser uses the API on this computer. */
  public static RemoteWebDriver createWithLocalApi() {
    ChromeOptions options = options();
    LocalApi.prepare(options);
    RemoteWebDriver driver = new ChromeDriver(options);
    LocalApi.redirect(driver);
    return driver;
  }

  private static ChromeOptions options() {
    ChromeOptions options = new ChromeOptions();
    options.enableBiDi();
    // With BiDi, Chrome closes every alert by itself. IGNORE leaves it open for the test
    options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.IGNORE);
    options.addArguments("--window-size=1440,900");
    if (Boolean.parseBoolean(ConfigReader.get("headless"))) {
      options.addArguments("--headless=new");
    }
    return options;
  }
}
