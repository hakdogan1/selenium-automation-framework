import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

/**
 * Counts the scenarios for test-counts.json. hakdogan.com reads this file from GitHub and shows the numbers.
 *
 * <p>java ci/TestCounts.java --write writes the file. Without --write it fails when a number is old.
 */
public class TestCounts {
  private static final Path FEATURES = Path.of("src/test/resources/features");
  private static final Path FILE = Path.of("test-counts.json");

  public static void main(String[] args) throws IOException {
    int ui = scenarios("uitesting", false);
    int demoShop = scenarios("demoshop", false);
    int other = scenarios("apitesting", false) + scenarios("dbtesting", false) + scenarios("fullstack", false);
    int total = scenarios("", false);
    if (total != ui + demoShop + other) {
      throw new IllegalStateException("A folder of " + FEATURES + " is in no group");
    }

    String text =
        """
        {
          "total": %d,
          "ui": %d,
          "demoShop": %d,
          "apiDbFullStack": %d,
          "smoke": %d,
          "regression": %d
        }
        """
            .formatted(total, ui, demoShop, other, scenarios("", true), total);
    if (List.of(args).contains("--write")) {
      Files.writeString(FILE, text);
    }
    if (!Files.exists(FILE) || !Files.readString(FILE).equals(text)) {
      System.err.println("FAIL: " + FILE + " is old. Run: java ci/TestCounts.java --write");
      System.exit(1);
    }
    System.out.println("PASS: " + total + " scenarios");
  }

  /** A Scenario is one, a Scenario Outline is one for each row of its examples. */
  private static int scenarios(String folder, boolean onlySmoke) throws IOException {
    int count = 0;
    try (Stream<Path> files = Files.walk(FEATURES.resolve(folder))) {
      for (Path file : files.filter(path -> path.toString().endsWith(".feature")).toList()) {
        String featureTags = "";
        String tags = "";
        boolean counts = false;
        int rows = -1; // -1: not in the examples
        for (String line : Files.readAllLines(file).stream().map(String::strip).toList()) {
          if (line.startsWith("@")) {
            tags += line + " ";
            rows = -1;
          } else if (line.startsWith("Feature:")) {
            featureTags = tags;
            tags = "";
          } else if (line.startsWith("Scenario")) {
            counts = !onlySmoke || List.of((featureTags + tags).split("\\s+")).contains("@smoke");
            tags = "";
            rows = -1;
            count += counts && line.startsWith("Scenario:") ? 1 : 0;
          } else if (line.startsWith("Examples:")) {
            rows = 0;
          } else if (line.startsWith("|") && rows >= 0) {
            // The first row has the names of the columns
            count += counts && rows++ > 0 ? 1 : 0;
            rows = Math.max(rows, 1);
          }
        }
      }
    }
    return count;
  }
}
