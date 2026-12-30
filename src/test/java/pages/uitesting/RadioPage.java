package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/radio/ */
public class RadioPage extends BasePage {
  private final By plans = By.cssSelector("[data-testid='radio-tier-group'] label");
  private final By selected = By.cssSelector("[data-testid='radio-selected']");

  public RadioPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/radio/");
  }

  public void choose(String plan) {
    click(By.id("radio-" + plan.toLowerCase()));
  }

  public String selectedPlans(String expected) {
    return checkedAfterWait(plans, expected);
  }

  public String message(String expected) {
    return textAfterWait(selected, expected);
  }
}
