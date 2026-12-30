package hooks;

import api.PracticeApi;
import io.cucumber.java.Before;
import steps.TestContext;

public class ApiHooks {
  private final PracticeApi api = new PracticeApi();
  private final TestContext context;

  public ApiHooks(TestContext context) {
    this.context = context;
  }

  /** Without the API, these scenarios fail with a clear message. They are never skipped. */
  @Before("@local")
  public void checkThatTheApiRuns() {
    try {
      api.health().then().statusCode(200);
    } catch (Exception | AssertionError e) {
      throw new IllegalStateException(
          "The practice API does not run. Start it in the folder qapractice-api: docker compose up -d --wait", e);
    }
  }

  /** The website must use the same API as the test. */
  @Before("@fullstack")
  public void useLocalApi() {
    context.useLocalApi();
  }
}
