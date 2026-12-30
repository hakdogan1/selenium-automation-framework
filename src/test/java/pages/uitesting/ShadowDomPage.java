package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/shadow-dom/ */
public class ShadowDomPage extends BasePage {
  private final By host = By.cssSelector("[data-testid='shadow-host']");
  // These two are inside the shadow root. A normal search does not find them
  private final By button = By.cssSelector("[data-testid='shadow-button']");
  private final By counter = By.cssSelector("[data-testid='shadow-counter']");

  public ShadowDomPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/shadow-dom/");
  }

  public void clickButton() {
    shadowRoot().findElement(button).click();
  }

  public String counter() {
    return shadowRoot().findElement(counter).getText();
  }

  private SearchContext shadowRoot() {
    return visible(host).getShadowRoot();
  }
}
