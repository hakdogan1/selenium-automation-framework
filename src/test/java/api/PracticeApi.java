package api;

import static io.restassured.RestAssured.given;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.List;
import java.util.Map;
import utils.ConfigReader;

/** All requests to the practice API: http://localhost:4000/docs */
public class PracticeApi {
  // The address is fixed: these tests can never change data on the internet
  public static final String ORIGIN = "http://127.0.0.1:" + Integer.parseInt(ConfigReader.get("api.port"));
  private static final String URL = ORIGIN + "/api/v1";
  public static final String QA_TOKEN = ConfigReader.get("api.qa.token");
  public static final String ADMIN_TOKEN = ConfigReader.get("api.admin.token");

  public Response health() {
    return request().get("/health");
  }

  /** This request is not in the report, because it has a password and the answer has a token. */
  public Response signIn(String email, String password) {
    return request().body(Map.of("email", email, "password", password)).post("/sessions");
  }

  /** After this request the token does not work any more. */
  public Response signOut(String token) {
    return requestWith(token).delete("/sessions/current");
  }

  /** This request is not in the report, because it has a password. */
  public Response addUserWithPassword(Map<String, String> user) {
    return request().header("Authorization", "Bearer " + ADMIN_TOKEN).body(user).post("/users");
  }

  public Response changeRole(String id, String role) {
    return requestWith(ADMIN_TOKEN).body(Map.of("role", role)).put("/users/{id}", id);
  }

  public Response addUser(Map<String, String> user) {
    return requestWith(ADMIN_TOKEN).body(user).post("/users");
  }

  public Response changeUser(String id, Map<String, String> changes) {
    return requestWith(ADMIN_TOKEN).body(changes).patch("/users/{id}", id);
  }

  public Response deleteUser(String id) {
    return requestWith(ADMIN_TOKEN).delete("/users/{id}", id);
  }

  public Response user(String id) {
    return user(id, ADMIN_TOKEN);
  }

  public Response user(String id, String token) {
    return requestWith(token).get("/users/{id}", id);
  }

  public Response allUsers(String token) {
    return requestWith(token).get("/users");
  }

  public Response addresses(String userId, String token) {
    return requestWith(token).get("/users/{id}/addresses", userId);
  }

  public Response addAddress(String userId, Map<String, String> address, String token) {
    return requestWith(token).body(address).post("/users/{id}/addresses", userId);
  }

  public Response deleteAddress(String userId, int addressId, String token) {
    return requestWith(token).delete("/users/{id}/addresses/{addressId}", userId, addressId);
  }

  public Response categories() {
    return reported().get("/categories");
  }

  public Response products(Map<String, Object> filter) {
    return reported().queryParams(filter).get("/products");
  }

  public Response product(String sku) {
    return reported().get("/products/{sku}", sku);
  }

  public Response addProduct(Map<String, Object> product, String token) {
    return requestWith(token).body(product).post("/products");
  }

  public Response changeProduct(String sku, Map<String, Object> changes) {
    return requestWith(ADMIN_TOKEN).body(changes).patch("/products/{sku}", sku);
  }

  public Response deleteProduct(String sku) {
    return requestWith(ADMIN_TOKEN).delete("/products/{sku}", sku);
  }

  public Response reviews(String sku) {
    return reported().get("/products/{sku}/reviews", sku);
  }

  public Response addReview(String sku, Map<String, Object> review, String token) {
    return requestWith(token).body(review).post("/products/{sku}/reviews", sku);
  }

  public int stock(String sku) {
    return request().get("/products/{sku}", sku).then().statusCode(200).extract().path("stock");
  }

  public Response createOrder(String sku, int quantity) {
    return createOrder(Map.of("sku", sku, "quantity", quantity, "paymentToken", "tok_training_visa"));
  }

  /** One order with more than one product. */
  public Response createOrder(String userId, List<Map<String, Object>> items) {
    return createOrder(Map.of("userId", userId, "items", items, "paymentToken", "tok_training_visa"));
  }

  public Response createOrder(String sku, int quantity, String token) {
    return requestWith(token)
        .body(Map.of("sku", sku, "quantity", quantity, "paymentToken", "tok_training_visa"))
        .post("/orders");
  }

  public Response order(String id) {
    return order(id, QA_TOKEN);
  }

  public Response order(String id, String token) {
    return requestWith(token).get("/orders/{id}", id);
  }

  public Response ordersWithoutToken() {
    return reported().get("/orders");
  }

  /** All orders that the owner of the token may see. The filter can be empty. */
  public Response orders(Map<String, Object> filter, String token) {
    return requestWith(token).queryParams(filter).queryParam("limit", 100).get("/orders");
  }

  public Response changeOrder(String id, String status) {
    return requestWith(ADMIN_TOKEN).body(Map.of("status", status)).patch("/orders/{id}", id);
  }

  public Response startReport() {
    return requestWith(QA_TOKEN).queryParam("format", "csv").get("/reports/export");
  }

  public Response report(String jobId) {
    return requestWith(QA_TOKEN).get("/reports/{jobId}", jobId);
  }

  public Response reportFile(String jobId) {
    return requestWith(QA_TOKEN).get("/reports/{jobId}/file", jobId);
  }

  /** The newest changes first. */
  public Response changeLog(String action) {
    return requestWith(ADMIN_TOKEN).queryParam("action", action).queryParam("limit", 100).get("/audit-log");
  }

  public Response changeLogAsTester() {
    return requestWith(QA_TOKEN).get("/audit-log");
  }

  public Response cancelOrder(String id) {
    return requestWith(QA_TOKEN).body(Map.of("status", "cancelled")).patch("/orders/{id}", id);
  }

  private Response createOrder(Map<String, Object> order) {
    return requestWith(QA_TOKEN).body(order).post("/orders");
  }

  private RequestSpecification request() {
    return given().baseUri(URL).contentType(ContentType.JSON);
  }

  private RequestSpecification requestWith(String token) {
    return reported().header("Authorization", "Bearer " + token);
  }

  /** The report shows the request and the answer, but not the token. */
  private RequestSpecification reported() {
    return request()
        .filter(new AllureRestAssured().configureHttpExchange(exchange -> exchange.redactHeader("Authorization")));
  }
}
