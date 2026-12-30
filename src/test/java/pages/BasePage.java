package pages;

import java.time.Duration;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Platform;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

/** Selenium does not wait by itself. Every page uses these methods. */
public abstract class BasePage {
  /** The key of a shortcut: Command on a Mac, Ctrl on other computers. */
  protected static final Keys SHORTCUT = Platform.getCurrent().is(Platform.MAC) ? Keys.COMMAND : Keys.CONTROL;

  protected final WebDriver driver;
  protected final WebDriverWait wait;

  protected BasePage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    // The page can draw an element again while Selenium reads it
    this.wait.ignoring(StaleElementReferenceException.class);
  }

  /** Opens a page. The site sets data-ready when the page can be used. */
  protected void openPage(String path) {
    driver.get(ConfigReader.get("base.url") + path);
    waitUntilReady();
  }

  /** Before this, a cover is over the page and a click does not reach the link. */
  protected void waitUntilReady() {
    wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("html[data-ready='true']")));
  }

  protected WebElement visible(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  protected void click(By locator) {
    wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
  }

  protected void type(By locator, String text) {
    WebElement field = visible(locator);
    field.clear();
    field.sendKeys(text);
  }

  /**
   * Typed keys give another time in a browser with AM and PM: "22:00" becomes 02:20 PM. So the field gets its value from
   * JavaScript, with the event that the page waits for.
   */
  protected void setTime(By locator, String time) {
    ((JavascriptExecutor) driver)
        .executeScript(
            "Object.getOwnPropertyDescriptor(HTMLInputElement.prototype, 'value').set.call(arguments[0], arguments[1]);"
                + "arguments[0].dispatchEvent(new Event('input', {bubbles: true}))",
            visible(locator),
            time);
  }

  /** Waits for the text, then returns the text on the page. The step compares the two. */
  protected String textAfterWait(By locator, String expected) {
    return valueAfterWait(() -> visible(locator).getText(), expected);
  }

  /** The same for a list: "A, B, C". An empty list gives "". */
  protected String listAfterWait(By locator, String expected) {
    return valueAfterWait(
        () -> driver.findElements(locator).stream().map(WebElement::getText).collect(Collectors.joining(", ")),
        expected);
  }

  /** The text inside a field. */
  protected String fieldAfterWait(By locator, String expected) {
    return valueAfterWait(() -> visible(locator).getDomProperty("value"), expected);
  }

  /** The labels of the checked boxes or radio buttons in a group: "A, B, C". */
  protected String checkedAfterWait(By labels, String expected) {
    return valueAfterWait(
        () ->
            driver.findElements(labels).stream()
                .filter(label -> label.findElement(By.tagName("input")).isSelected())
                .map(WebElement::getText)
                .collect(Collectors.joining(", ")),
        expected);
  }

  /** The same for any other value of the page. */
  protected String valueAfterWait(Supplier<String> value, String expected) {
    try {
      wait.until(page -> value.get().equals(expected));
    } catch (TimeoutException e) {
      // The value did not come. The check in the step shows the real value.
    }
    return value.get();
  }

  protected void waitUntilGone(By locator) {
    wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
  }
}
