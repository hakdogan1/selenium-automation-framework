package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Reads the settings and logins. The first value it finds wins: -D, configuration.properties, the example file. */
public final class ConfigReader {
  private static final Properties FILE = load();

  private ConfigReader() {}

  /** A value from the command line (-Dheadless=true) wins over the files. */
  public static String get(String key) {
    String value = System.getProperty(key, FILE.getProperty(key));
    if (value == null || value.isBlank()) {
      throw new IllegalStateException("No value for '" + key + "' in configuration.properties");
    }
    return value;
  }

  /** configuration.properties is not in Git. Without it, the tests use the demo values of the example file. */
  private static Properties load() {
    Properties properties = new Properties();
    for (String file : new String[] {"/configuration.properties.example", "/configuration.properties"}) {
      try (InputStream in = ConfigReader.class.getResourceAsStream(file)) {
        if (in != null) {
          properties.load(in);
        }
      } catch (IOException e) {
        throw new IllegalStateException("Cannot read " + file, e);
      }
    }
    return properties;
  }
}
