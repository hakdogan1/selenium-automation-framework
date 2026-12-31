package steps.apitesting;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import api.PracticeApi;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ProductSteps {
  private final PracticeApi api = new PracticeApi();
  private final ApiContext context;
  // A new number for each run, so two runs never meet
  private final String sku = "API-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
  private final Map<String, Object> newProduct =
      Map.of("sku", sku, "name", "My Test Card", "category", "Gift Cards", "price", 19.9, "stock", 10);

  public ProductSteps(ApiContext context) {
    this.context = context;
  }

  @When("the user asks for {string} up to {int} dollars")
  public void filter(String category, int maxPrice) {
    context.remember(api.products(Map.of("category", category, "maxPrice", maxPrice)));
  }

  @Then("every product is in {string} and costs at most {int} dollars")
  public void productsMatchTheFilter(String category, int maxPrice) {
    JsonPath answer = context.answer().jsonPath();
    List<String> categories = answer.getList("data.category");
    assertFalse(categories.isEmpty());
    assertEquals(List.of(), categories.stream().filter(name -> !name.equals(category)).toList());
    List<Number> prices = answer.getList("data.price");
    assertEquals(List.of(), prices.stream().filter(price -> price.doubleValue() > maxPrice).toList());
  }

  @When("the user opens the product {string}")
  public void openProduct(String sku) {
    context.remember(api.product(sku));
  }

  @When("the user opens page {int} of {string} with {int} products on a page")
  public void openPage(int page, String category, int limit) {
    context.remember(api.products(Map.of("category", category, "page", page, "limit", limit)));
  }

  @Then("the answer is page {int} and page 1 and 2 show every product of {string} once")
  public void pagesShowEveryProduct(int page, String category) {
    JsonPath second = context.answer().jsonPath();
    int limit = second.getInt("limit");
    List<String> all = skus(Map.of("category", category, "limit", 100));
    List<String> first = skus(Map.of("category", category, "page", 1, "limit", limit));
    assertEquals(page, second.getInt("page"));
    assertEquals(all.size(), second.getInt("total"));
    assertEquals(limit, first.size());
    assertFalse(second.getList("data").isEmpty());

    // The same products in the same order
    List<String> both = new ArrayList<>(first);
    both.addAll(second.getList("data.sku", String.class));
    assertEquals(all, both);
  }

  @When("the user asks for {int} products")
  public void askForProducts(int limit) {
    context.remember(api.products(Map.of("limit", limit)));
  }

  @Then("the error names the field {string}")
  public void errorNamesField(String field) {
    context.answer().then().body("details[0].in", equalTo("query")).body("details.field", equalTo(List.of(field)));
  }

  @When("the user asks for the categories")
  public void askForCategories() {
    context.remember(api.categories());
  }

  @Then("the category {string} has the same number of products as the product list")
  public void categoryHasNumberOfProducts(String category) {
    int total = api.products(Map.of("category", category)).then().statusCode(200).extract().path("total");
    assertTrue(total > 0);
    List<Integer> counts =
        context.answer().jsonPath().param("name", category).getList("data.findAll { it.name == name }.productCount");
    assertEquals(List.of(total), counts);
  }

  @When("the admin adds a product")
  public void addProduct() {
    context.remember(api.addProduct(newProduct, PracticeApi.ADMIN_TOKEN));
  }

  @When("the tester adds a product")
  public void addProductAsTester() {
    context.remember(api.addProduct(newProduct, PracticeApi.QA_TOKEN));
  }

  @Then("the answer has the values of the product")
  public void answerHasTheProduct() {
    checkProduct(context.answer().jsonPath(), 19.9);
    context.answer().then().body("currency", equalTo("USD")).body("isActive", equalTo(true));
  }

  @When("the admin changes the price to {double}")
  public void changePrice(double price) {
    context.remember(api.changeProduct(sku, Map.of("price", price)));
  }

  @Then("the shop shows the same product for {double}")
  public void shopShowsProduct(double price) {
    checkProduct(api.product(sku).then().statusCode(200).extract().jsonPath(), price);
  }

  @When("the admin deletes the product")
  public void deleteProduct() {
    context.remember(api.deleteProduct(sku));
  }

  @Then("the shop does not have the product")
  public void productIsGone() {
    api.product(sku).then().statusCode(404);
  }

  private void checkProduct(JsonPath product, double price) {
    assertEquals(sku, product.getString("sku"));
    assertEquals("My Test Card", product.getString("name"));
    assertEquals("Gift Cards", product.getString("category"));
    assertEquals(10, product.getInt("stock"));
    assertEquals(price, product.getDouble("price"), 0.001);
  }

  private List<String> skus(Map<String, Object> filter) {
    return api.products(filter).then().statusCode(200).extract().path("data.sku");
  }
}
