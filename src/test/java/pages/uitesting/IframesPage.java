package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/iframes/ */
public class IframesPage extends BasePage {
  private final By frame = By.id("nested-frame");
  // These two are inside the frame
  private final By message = By.id("i");
  private final By send = By.id("b");
  // This one is on the page
  private final By counter = By.cssSelector("[data-testid='frame-counter']");

  public IframesPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/iframes/");
  }

  public void typeMessage(String text) {
    inFrame(() -> type(message, text));
  }

  public void pressEnter() {
    inFrame(() -> visible(message).sendKeys(Keys.ENTER));
  }

  public void clickSend() {
    inFrame(() -> click(send));
  }

  public String counter(String expected) {
    return textAfterWait(counter, expected);
  }

  /** Goes into the frame, does the action and always comes back to the page. */
  private void inFrame(Runnable action) {
    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frame));
    try {
      action.run();
    } finally {
      driver.switchTo().defaultContent();
    }
  }
}
