package utils;

import api.PracticeApi;
import java.net.URI;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Network;
import org.openqa.selenium.bidi.network.AddInterceptParameters;
import org.openqa.selenium.bidi.network.ContinueRequestParameters;
import org.openqa.selenium.bidi.network.InterceptPhase;
import org.openqa.selenium.bidi.network.RequestData;
import org.openqa.selenium.bidi.network.UrlPattern;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * The website sends its orders to the API on the internet. For the Full Stack scenarios, Selenium sends them to the API
 * on this computer, because the test reads the database on this computer.
 */
public final class LocalApi {
  private static final String ONLINE_API = "api.qapractice.hakdogan.com";

  private LocalApi() {}

  /** Before the browser starts. */
  static void prepare(ChromeOptions options) {
    String site = URI.create(ConfigReader.get("base.url")).getHost();
    // This browser can open only the website and this computer. So an order can never reach the internet
    options.addArguments("--host-resolver-rules=MAP * ~NOTFOUND, EXCLUDE " + site + ", EXCLUDE 127.0.0.1");
    // The API on this computer does not know the website, so Chrome would refuse its answers (CORS)
    options.addArguments("--disable-web-security");
  }

  /** After the browser starts: WebDriver BiDi stops each request to the online API and changes its address. */
  static void redirect(WebDriver driver) {
    Network network = new Network(driver);
    network.onBeforeRequestSent(
        event -> {
          if (event.isBlocked()) {
            // Not in the thread of the event: it must stay free for the answer of the browser
            Thread.startVirtualThread(() -> sendToThisComputer(network, event.getRequest()));
          }
        });
    network.addIntercept(
        new AddInterceptParameters(InterceptPhase.BEFORE_REQUEST_SENT)
            .urlPattern(new UrlPattern().protocol("https").hostname(ONLINE_API)));
  }

  private static void sendToThisComputer(Network network, RequestData request) {
    String url = request.getUrl().replace("https://" + ONLINE_API, PracticeApi.ORIGIN);
    network.continueRequest(new ContinueRequestParameters(request.getRequestId()).url(url));
  }
}
