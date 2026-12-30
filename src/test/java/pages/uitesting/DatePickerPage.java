package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/date-picker/ */
public class DatePickerPage extends BasePage {
  private final By time = By.id("date-time");
  private final By date = By.cssSelector("[data-testid='date-input']");
  private final By openCalendar = By.id("date-open");
  private final By days = By.cssSelector("[data-testid^='date-cell-']");

  public DatePickerPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/date-picker/");
  }

  public void changeTime(String newTime) {
    setTime(time, newTime);
  }

  public void openCalendar() {
    click(openCalendar);
    visible(days);
  }

  /** The same button opens and closes the calendar. */
  public void closeCalendar() {
    click(openCalendar);
  }

  public void pick(int day) {
    click(By.id("date-cell-" + day));
  }

  public String date(String expected) {
    return fieldAfterWait(date, expected);
  }

  public void waitUntilCalendarIsClosed() {
    waitUntilGone(days);
  }
}
