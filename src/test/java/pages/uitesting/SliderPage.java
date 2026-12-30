package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/slider/ */
public class SliderPage extends BasePage {
  private static final String BUG = "slider-bug-";

  private final By slider = By.id("qa-slider");
  private final By directInput = By.cssSelector("[data-testid='slider-direct-input']");
  private final By bugSwitches = By.cssSelector("input[data-testid^='" + BUG + "']");
  private final By lastInteraction = By.cssSelector("[data-testid='slider-last-interaction'] p:last-child");
  private final By submittedValue = By.cssSelector("[data-testid='slider-submitted-value'] p:last-child");
  // The newest event is the first one
  private final By inputEvent = By.cssSelector("[data-testid='slider-event-input'] span:last-child");

  public SliderPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/slider/");
  }

  /** Turns on only this bug. "" turns all of them off. */
  public void turnOnOnly(String bug) {
    visible(bugSwitches);
    for (WebElement bugSwitch : driver.findElements(bugSwitches)) {
      boolean on = bugSwitch.getDomAttribute("data-testid").equals(BUG + bug);
      if (bugSwitch.isSelected() != on) {
        bugSwitch.click();
      }
    }
  }

  public void press(Keys key, int times) {
    WebElement element = visible(slider);
    for (int i = 0; i < times; i++) {
      element.sendKeys(key);
    }
  }

  /** clear() makes the value 0, not empty. So the new number replaces the selected one. */
  public void setValue(int value) {
    visible(directInput).sendKeys(Keys.chord(SHORTCUT, "a"), String.valueOf(value));
  }

  /** The value must be 50 before this: then the button of the slider is in the middle. */
  public void dragToEnd() {
    WebElement element = visible(slider);
    new Actions(driver)
        .moveToElement(element)
        .clickAndHold()
        .moveByOffset(element.getSize().getWidth() / 2, 0)
        .release()
        .perform();
  }

  public String value(String expected) {
    return fieldAfterWait(slider, expected);
  }

  public String submittedValue(String expected) {
    return textAfterWait(submittedValue, expected);
  }

  public String lastInteraction(String expected) {
    return textAfterWait(lastInteraction, expected);
  }

  public String newestInputEvent(String expected) {
    return textAfterWait(inputEvent, expected);
  }
}
