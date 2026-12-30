package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Reads configuration.properties. */
public final class ConfigReader {
  private static final Properties FILE = load();

  private ConfigReader() {}

  /** A value from the command line (-Dheadless=true) wins over the file. */
  public static String get(String key) {
    String value = System.getProperty(key, FILE.getProperty(key));
    if (value == null || value.isBlank()) {
      throw new IllegalStateException("No value for '" + key + "' in configuration.properties");
    }
    return value;
  }

  private static Properties load() {
    try (InputStream in = ConfigReader.class.getResourceAsStream("/configuration.properties")) {
      Properties properties = new Properties();
      properties.load(in);
      return properties;
    } catch (IOException e) {
      throw new IllegalStateException("Cannot read configuration.properties", e);
    }
  }
}
