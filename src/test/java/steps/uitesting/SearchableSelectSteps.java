package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Keys;
import pages.uitesting.SearchableSelectPage;
import steps.TestContext;

public class SearchableSelectSteps {
  private final SearchableSelectPage searchableSelectPage;

  public SearchableSelectSteps(TestContext context) {
    this.searchableSelectPage = new SearchableSelectPage(context.driver());
  }

  @Given("the Searchable Select page is open")
  public void openPage() {
    searchableSelectPage.open();
  }

  @When("the user types {string} in the country field")
  public void search(String text) {
    searchableSelectPage.search(text);
  }

  @When("the user clicks the country {string}")
  public void choose(String name) {
    searchableSelectPage.choose(name);
  }

  @When("the user goes into the country field")
  public void focusCountry() {
    searchableSelectPage.focusCountry();
  }

  @When("the user presses the down arrow in the country field")
  public void pressDown() {
    searchableSelectPage.press(Keys.ARROW_DOWN);
  }

  @When("the user presses Enter in the country field")
  public void pressEnter() {
    searchableSelectPage.press(Keys.ENTER);
  }

  @Then("the only country in the list is {string}")
  public void onlyCountryIs(String expected) {
    assertEquals(expected, searchableSelectPage.countries(expected));
  }

  @Then("no country is in the list")
  public void noCountryInList() {
    assertEquals("", searchableSelectPage.countries(""));
  }

  @Then("the marked country is {string}")
  public void markedCountryIs(String expected) {
    assertEquals(expected, searchableSelectPage.markedCountry(expected));
  }

  @Then("the list of countries says {string}")
  public void listSays(String expected) {
    assertEquals(expected, searchableSelectPage.noMatchMessage(expected));
  }

  @Then("the list of countries is open")
  public void listIsOpen() {
    searchableSelectPage.waitUntilListIsOpen();
  }

  @Then("the list of countries is closed")
  public void listIsClosed() {
    searchableSelectPage.waitUntilListIsClosed();
  }

  @Then("the selected country is {string}")
  public void selectedCountryIs(String name) {
    String expected = "Selected: " + name;
    assertEquals(expected, searchableSelectPage.selected(expected));
  }

  @Then("no country is selected")
  public void noCountryIsSelected() {
    selectedCountryIs("—");
  }

  @Then("the country field has the text {string}")
  public void fieldTextIs(String expected) {
    assertEquals(expected, searchableSelectPage.fieldText(expected));
  }
}
