package pages.uitesting;

import java.nio.file.Path;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import pages.BasePage;

/** Seven forms work the same way, so filling and sending are written once here. */
public abstract class FormPage extends BasePage {
  private static final Path FILES = Path.of("src/test/resources/files");
  private final String form;

  protected FormPage(WebDriver driver, String form) {
    super(driver);
    this.form = form;
  }

  public void open() {
    openPage("/ui-testing/" + form + "/");
  }

  /** Fills the given fields and sends the form. */
  public void send(Map<String, String> values) {
    values.forEach(this::fill);
    click(testId("submit"));
  }

  private void fill(String label, String value) {
    // "Postal Code" is the field "postal-code"
    By field = testId(label.toLowerCase().replace(' ', '-'));
    WebElement element = visible(field);
    if (element.getTagName().equals("select")) {
      new Select(element).selectByValue(value);
    } else if ("checkbox".equals(element.getDomAttribute("type"))) {
      if (!element.isSelected()) element.click();
    } else if ("file".equals(element.getDomAttribute("type"))) {
      element.sendKeys(FILES.resolve(value).toAbsolutePath().toString());
    } else {
      type(field, value);
    }
  }

  private By testId(String name) {
    return By.cssSelector("[data-testid='" + form + "-" + name + "']");
  }
}
