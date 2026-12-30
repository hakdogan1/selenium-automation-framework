package steps.uitesting;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import java.util.LinkedHashMap;
import java.util.Map;
import pages.uitesting.ProfileUpdateFormPage;
import steps.TestContext;

public class ProfileUpdateFormSteps {
  private final ProfileUpdateFormPage profileUpdateFormPage;
  private final Map<String, String> profile = new LinkedHashMap<>();

  public ProfileUpdateFormSteps(TestContext context) {
    this.profileUpdateFormPage = new ProfileUpdateFormPage(context.driver());
  }

  @Given("the Profile Update Form page is open")
  public void openPage() {
    profileUpdateFormPage.open();
  }

  @Given("the profile is:")
  public void rememberData(Map<String, String> values) {
    profile.putAll(values);
  }

  @When("the user updates the profile")
  public void update() {
    profileUpdateFormPage.send(profile);
  }

  @When("the user updates the profile with the picture {string}")
  public void updateWithPicture(String file) {
    profile.put("Avatar Upload", file);
    profileUpdateFormPage.send(profile);
  }
}
