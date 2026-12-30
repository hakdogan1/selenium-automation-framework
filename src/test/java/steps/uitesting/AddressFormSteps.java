package steps.uitesting;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import java.util.LinkedHashMap;
import java.util.Map;
import pages.uitesting.AddressFormPage;
import steps.TestContext;

public class AddressFormSteps {
  private final AddressFormPage addressFormPage;
  private final Map<String, String> address = new LinkedHashMap<>();

  public AddressFormSteps(TestContext context) {
    this.addressFormPage = new AddressFormPage(context.driver());
  }

  @Given("the Address Form page is open")
  public void openPage() {
    addressFormPage.open();
  }

  @Given("the address is:")
  public void rememberData(Map<String, String> values) {
    address.putAll(values);
  }

  @When("the user saves the address")
  public void save() {
    addressFormPage.send(address);
  }

  @When("the user saves the address without a country")
  public void saveWithoutCountry() {
    address.remove("Country");
    addressFormPage.send(address);
  }

  @When("the user saves the address with the postal code {string}")
  public void saveWithPostalCode(String code) {
    address.put("Postal Code", code);
    addressFormPage.send(address);
  }
}
