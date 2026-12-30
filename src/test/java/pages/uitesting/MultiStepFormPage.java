package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/form-multi-step/ */
public class MultiStepFormPage extends BasePage {
  private final By progress = By.cssSelector("[data-testid='form-multi-step-progress']");
  private final By firstName = By.cssSelector("[data-testid='form-multi-step-first-name']");
  private final By email = By.cssSelector("[data-testid='form-multi-step-email']");
  private final By address = By.cssSelector("[data-testid='form-multi-step-address']");
  private final By city = By.cssSelector("[data-testid='form-multi-step-city']");
  private final By language = By.id("form-multi-step-language");
  private final By review = By.xpath("//p[text()='Review']/following-sibling::p");
  private final By back = By.cssSelector("[data-testid='form-multi-step-back']");
  private final By next = By.cssSelector("[data-testid='form-multi-step-next']");
  private final By submit = By.cssSelector("[data-testid='form-multi-step-submit']");

  public MultiStepFormPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/form-multi-step/");
  }

  public void enterPerson(String name, String mail) {
    type(firstName, name);
    type(email, mail);
  }

  public void enterAddress(String street, String town) {
    type(address, street);
    type(city, town);
  }

  public void chooseLanguage(String name) {
    new Select(visible(language)).selectByVisibleText(name);
  }

  public void next() {
    click(next);
  }

  public void back() {
    click(back);
  }

  public void submit() {
    click(submit);
  }

  public String openStep(String expected) {
    return textAfterWait(progress, expected);
  }

  public String review(String expected) {
    return textAfterWait(review, expected);
  }

  public String firstName(String expected) {
    return valueAfterWait(() -> visible(firstName).getDomProperty("value"), expected);
  }

  public String email(String expected) {
    return valueAfterWait(() -> visible(email).getDomProperty("value"), expected);
  }
}
