package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/checkbox/ */
public class CheckboxPage extends BasePage {
  // The children, without "Select all"
  private final By squads = By.xpath("//*[@data-testid='checkbox-demo']//label[not(input[@id='chk-all'])]");
  private final By state = By.cssSelector("[data-testid='chk-state']");

  public CheckboxPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/checkbox/");
  }

  /** Clicks only if the box is not already in this state. */
  public void setChecked(String name, boolean checked) {
    if (visible(box(name)).isSelected() != checked) {
      click(box(name));
    }
  }

  public String checkedSquads(String expected) {
    return checkedAfterWait(squads, expected);
  }

  public boolean isChecked(String name) {
    return visible(box(name)).isSelected();
  }

  /** Half selected is not in the HTML. Only the DOM property "indeterminate" has it. */
  public String halfSelected(String name, String expected) {
    return valueAfterWait(() -> visible(box(name)).getDomProperty("indeterminate"), expected);
  }

  public String state(String expected) {
    return textAfterWait(state, expected);
  }

  private static By box(String name) {
    return By.xpath("//*[@data-testid='checkbox-demo']//label[normalize-space()='" + name + "']/input");
  }
}
