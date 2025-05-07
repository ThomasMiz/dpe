package edu.itba.class4.exchange.application.exchangerate.config;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.Properties;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class HttpConfiguration {
  private static final Properties properties = new Properties();

  static {
    try (final var input =
        HttpConfiguration.class.getClassLoader().getResourceAsStream("config.properties")) {
      if (input != null) {
        properties.load(input);
      }
    } catch (IOException ex) {
      log.error("Error loading properties", ex);
      // Leave properties empty.
    }
  }

  public static String getBaseURL() {
    return properties.getProperty("baseUrl");
  }

  public static String getApiKey() {
    return properties.getProperty("apiKey");
  }
}
