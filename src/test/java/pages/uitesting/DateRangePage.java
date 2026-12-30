package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/date-range/ */
public class DateRangePage extends BasePage {
  private final By startTime = By.cssSelector("[data-testid='range-start-time']");
  private final By endTime = By.cssSelector("[data-testid='range-end-time']");
  private final By openCalendar = By.id("range-open");
  private final By days = By.cssSelector("[data-testid^='range-cell-']");
  private final By range = By.cssSelector("[data-testid='range-chip']");

  public DateRangePage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/date-range/");
  }

  public void changeTimes(String start, String end) {
    setTime(startTime, start);
    setTime(endTime, end);
  }

  public void openCalendar() {
    click(openCalendar);
    visible(days);
  }

  /** The same button opens and closes the calendar. */
  public void closeCalendar() {
    click(openCalendar);
  }

  /** Waits until the page shows the day. A faster second click could read the old range. */
  public void pick(int day) {
    String before = visible(range).getText();
    click(By.id("range-cell-" + day));
    wait.until(page -> !visible(range).getText().equals(before));
  }

  public String range(String expected) {
    return textAfterWait(range, expected);
  }

  public void waitUntilCalendarIsClosed() {
    waitUntilGone(days);
  }
}
