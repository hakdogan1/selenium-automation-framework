package steps.apitesting;

import io.restassured.response.Response;

/** The last answer of the API. All step classes of the scenario share it. */
public class ApiContext {
  private Response answer;
  private String userId;
  private String token;

  public Response answer() {
    return answer;
  }

  public void remember(Response answer) {
    this.answer = answer;
  }

  /** The user who is signed in. */
  public void rememberSession(Response session) {
    userId = session.path("userId");
    token = session.path("token");
  }

  public String userId() {
    return userId;
  }

  public String token() {
    return token;
  }
}
