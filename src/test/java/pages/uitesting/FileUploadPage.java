package pages.uitesting;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

/** https://qapractice.hakdogan.com/ui-testing/file-upload/ */
public class FileUploadPage extends BasePage {
  private static final Path FILES = Path.of("src/test/resources/files");

  private final By file = By.id("upload-input");
  private final By fileName = By.cssSelector("label[for='upload-input'] + span");
  private final By picture = By.cssSelector("[data-testid='upload-preview']");
  private final By error = By.cssSelector("[data-testid='upload-error']");

  public FileUploadPage(WebDriver driver) {
    super(driver);
  }

  public void open() {
    openPage("/ui-testing/file-upload/");
  }

  /** Sends the path to the file field. The window of the computer never opens. */
  public void choose(String name) {
    choose(FILES.resolve(name));
  }

  /** Makes a real PNG picture bigger, so no big file is in the project. */
  public void choosePictureWithSize(int bytes) throws IOException {
    byte[] picture = Files.readAllBytes(FILES.resolve("qa-avatar.png"));
    Path bigPicture = Files.createTempFile("qa-avatar-", ".png");
    try {
      Files.write(bigPicture, Arrays.copyOf(picture, bytes));
      choose(bigPicture);
      // The page needs the file until it has checked it
      visible(error);
    } finally {
      Files.delete(bigPicture);
    }
  }

  private void choose(Path path) {
    driver.findElement(file).sendKeys(path.toAbsolutePath().toString());
  }

  public String fileName(String expected) {
    return textAfterWait(fileName, expected);
  }

  public boolean pictureIsShown() {
    return visible(picture).isDisplayed();
  }

  public boolean hasPicture() {
    return !driver.findElements(picture).isEmpty();
  }

  public boolean hasError() {
    return !driver.findElements(error).isEmpty();
  }

  public String error(String expected) {
    return textAfterWait(error, expected);
  }
}
