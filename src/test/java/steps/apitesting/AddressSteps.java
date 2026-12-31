package steps.apitesting;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import api.PracticeApi;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import java.util.Map;

public class AddressSteps {
  private final PracticeApi api = new PracticeApi();
  private final ApiContext context;
  private Map<String, Object> newAddress;
  private List<Map<String, Object>> addressesBefore;

  public AddressSteps(ApiContext context) {
    this.context = context;
  }

  @When("the user adds this address:")
  public void addAddress(Map<String, String> address) {
    context.remember(api.addAddress(context.userId(), address, context.token()));
    newAddress = context.answer().path("$");
  }

  @Then("the answer has these values:")
  public void answerHasValues(Map<String, String> values) {
    values.forEach((field, value) -> context.answer().then().body(field, equalTo(value)));
  }

  @Then("the address is in the list of the user")
  public void addressIsInTheList() {
    assertTrue(addresses(context.userId(), context.token()).contains(newAddress));
  }

  @When("the user deletes the address")
  public void deleteAddress() {
    context.remember(api.deleteAddress(context.userId(), (int) newAddress.get("id"), context.token()));
  }

  @Then("the address is not in the list of the user")
  public void addressIsNotInTheList() {
    assertFalse(addresses(context.userId(), context.token()).contains(newAddress));
  }

  @Given("the test knows the addresses of the user {string}")
  public void rememberAddresses(String userId) {
    addressesBefore = addresses(userId, PracticeApi.ADMIN_TOKEN);
  }

  @When("the user adds this address for the user {string}:")
  public void addAddressFor(String userId, Map<String, String> address) {
    context.remember(api.addAddress(userId, address, context.token()));
  }

  @Then("the user {string} has the same addresses as before")
  public void addressesAreTheSame(String userId) {
    assertEquals(addressesBefore, addresses(userId, PracticeApi.ADMIN_TOKEN));
  }

  private List<Map<String, Object>> addresses(String userId, String token) {
    return api.addresses(userId, token).then().statusCode(200).extract().path("data");
  }
}
