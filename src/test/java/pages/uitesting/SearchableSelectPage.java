package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/searchable-select/ — not a real select element, so the Select class does not work here */
public class SearchableSelectPage extends BasePage {
  private final By country = By.id("country-input");
  private final By list = By.cssSelector("[data-testid='country-list']");
  // The first span of an option is the flag
  private final By options = By.cssSelector("[role='option'] span:last-child");
  private final By markedOption = By.cssSelector("[role='option'][aria-selected='true'] span:last-child");
  private final By noMatch = By.cssSelector("[data-testid='country-empty']");
  private final By selected = By.cssSelector("[data-testid='country-selected']");

  public SearchableSelectPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/searchable-select/");
  }

  public void search(String text) {
    type(country, text);
  }

  public void choose(String name) {
    click(By.xpath("//*[@role='option'][span[last()]='" + name + "']"));
  }

  /** Only the focus, without a click. */
  public void focusCountry() {
    ((JavascriptExecutor) driver).executeScript("arguments[0].focus()", visible(country));
  }

  public void press(Keys key) {
    visible(country).sendKeys(key);
  }

  public String countries(String expected) {
    return listAfterWait(options, expected);
  }

  public String markedCountry(String expected) {
    return textAfterWait(markedOption, expected);
  }

  public String noMatchMessage(String expected) {
    return textAfterWait(noMatch, expected);
  }

  public String selected(String expected) {
    return textAfterWait(selected, expected);
  }

  public String fieldText(String expected) {
    return fieldAfterWait(country, expected);
  }

  public void waitUntilListIsOpen() {
    visible(list);
  }

  public void waitUntilListIsClosed() {
    waitUntilGone(list);
  }
}
