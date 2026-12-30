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
  private static final String QA_TOKEN = ConfigReader.get("api.qa.token");
  private static final String ADMIN_TOKEN = ConfigReader.get("api.admin.token");

  public Response health() {
    return request().get("/health");
  }

  /** This request is not in the report, because it has a password and the answer has a token. */
  public Response signIn(String email, String password) {
    return request().body(Map.of("email", email, "password", password)).post("/sessions");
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

  public Response order(String id) {
    return requestWith(QA_TOKEN).get("/orders/{id}", id);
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

  /** The report shows the request and the answer, but not the token. */
  private RequestSpecification requestWith(String token) {
    AllureRestAssured report =
        new AllureRestAssured().configureHttpExchange(exchange -> exchange.redactHeader("Authorization"));
    return request().header("Authorization", "Bearer " + token).filter(report);
  }
}
