package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Script;

/** Gives the page a fixed "today", so a calendar always opens on the same month. */
public final class BrowserDate {
  private BrowserDate() {}

  /** Before the page opens: WebDriver BiDi runs this script before the scripts of the page. */
  public static void fix(WebDriver driver, String day) {
    // Noon UTC is the same day in almost every time zone
    try (Script script = new Script(driver)) {
      script.addPreloadScript(
          """
          () => {
            const now = Date.parse('%sT12:00:00Z');
            window.Date = class extends Date {
              constructor(...values) {
                if (values.length) super(...values);
                else super(now);
              }
              static now() {
                return now;
              }
            };
          }
          """
              .formatted(day));
    }
  }
}
