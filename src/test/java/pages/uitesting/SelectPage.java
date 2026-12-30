package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/select/ */
public class SelectPage extends BasePage {
  private final By tool = By.id("select-tool");
  private final By summary = By.cssSelector("[data-testid='select-summary']");

  public SelectPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/select/");
  }

  /** The Select class works only with a real select element. */
  public void select(String name) {
    new Select(visible(tool)).selectByVisibleText(name);
  }

  public String summary(String expected) {
    return textAfterWait(summary, expected);
  }
}
