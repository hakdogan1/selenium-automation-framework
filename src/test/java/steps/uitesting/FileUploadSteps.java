package steps.uitesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.io.IOException;
import pages.uitesting.FileUploadPage;
import steps.TestContext;

public class FileUploadSteps {
  private final FileUploadPage fileUploadPage;

  public FileUploadSteps(TestContext context) {
    this.fileUploadPage = new FileUploadPage(context.driver());
  }

  @Given("the File Upload page is open")
  public void openPage() {
    fileUploadPage.open();
  }

  @When("the user chooses the file {string}")
  public void choose(String name) {
    fileUploadPage.choose(name);
  }

  @Then("the page shows the file name {string}")
  public void fileNameIs(String expected) {
    assertEquals(expected, fileUploadPage.fileName(expected));
  }

  @Then("the picture is shown")
  public void pictureIsShown() {
    assertTrue(fileUploadPage.pictureIsShown());
  }

  @Then("no picture is shown")
  public void noPictureIsShown() {
    assertFalse(fileUploadPage.hasPicture());
  }

  @Then("the upload error is {string}")
  public void errorIs(String expected) {
    assertEquals(expected, fileUploadPage.error(expected));
  }

  @When("the user chooses a PNG picture with {int} bytes")
  public void choosePictureWithSize(int bytes) throws IOException {
    fileUploadPage.choosePictureWithSize(bytes);
  }

  @Then("no upload error is shown")
  public void noErrorIsShown() {
    assertFalse(fileUploadPage.hasError());
  }
}
