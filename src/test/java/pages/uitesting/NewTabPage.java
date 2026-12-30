package pages.uitesting;

import java.util.regex.Pattern;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/new-tab/ */
public class NewTabPage extends BasePage {
  private final By link = By.id("tab-link");
  private final By title = By.tagName("h1");
  private String firstTab;

  public NewTabPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/new-tab/");
  }

  /** Selenium stays in the first tab. The test must go to the new tab. */
  public void openNewTab() {
    firstTab = driver.getWindowHandle();
    click(link);
    wait.until(ExpectedConditions.numberOfWindowsToBe(2));
    for (String tab : driver.getWindowHandles()) {
      if (!tab.equals(firstTab)) {
        driver.switchTo().window(tab);
      }
    }
    waitUntilReady();
  }

  public void goToFirstTab() {
    driver.switchTo().window(firstTab);
  }

  public void clickLink(String text) {
    click(By.linkText(text));
  }

  public void waitForAddress(String end) {
    wait.until(ExpectedConditions.urlMatches(Pattern.quote(end) + "$"));
  }

  public String title(String expected) {
    return textAfterWait(title, expected);
  }
}
