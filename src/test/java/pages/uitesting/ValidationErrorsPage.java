package pages.uitesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/form-validation-errors/ */
public class ValidationErrorsPage extends BasePage {
  public ValidationErrorsPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/form-validation-errors/");
  }

  public void clickButton(String name) {
    click(By.xpath("//*[@data-testid='form-validation-errors-form']//button[normalize-space()='" + name + "']"));
  }
}
