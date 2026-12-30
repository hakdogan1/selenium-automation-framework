package steps.apitesting;

import io.restassured.response.Response;

/** The last answer of the API. All step classes of the scenario share it. */
public class ApiContext {
  private Response answer;

  public Response answer() {
    return answer;
  }

  public void remember(Response answer) {
    this.answer = answer;
  }
}
