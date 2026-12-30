package steps.uitesting;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import java.util.LinkedHashMap;
import java.util.Map;
import pages.uitesting.RegisterFormPage;
import steps.TestContext;

public class RegisterFormSteps {
  private final RegisterFormPage registerFormPage;
  private final Map<String, String> user = new LinkedHashMap<>();

  public RegisterFormSteps(TestContext context) {
    this.registerFormPage = new RegisterFormPage(context.driver());
  }

  @Given("the Register Form page is open")
  public void openPage() {
    registerFormPage.open();
  }

  @Given("the data of the new user is:")
  public void rememberData(Map<String, String> values) {
    user.putAll(values);
  }

  @When("the user registers")
  public void register() {
    registerFormPage.send(user);
  }

  @When("the user registers and confirms the password with {string}")
  public void registerWithOtherPassword(String password) {
    user.put("Confirm Password", password);
    registerFormPage.send(user);
  }

  @When("the user registers with an empty form")
  public void registerWithEmptyForm() {
    registerFormPage.send(Map.of());
  }
}
