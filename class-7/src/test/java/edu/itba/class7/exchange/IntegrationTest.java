package edu.itba.class7.exchange;

import static org.mockito.Mockito.when;

import java.io.IOException;

import edu.itba.class7.exchange.boot.config.ExchangeApiConfig;
import edu.itba.class7.exchange.boot.config.ExchangeApiConfigItem;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

public abstract class IntegrationTest {

  protected MockWebServer mockWebServer;

  @MockitoBean
  protected ExchangeApiConfig exchangeApiConfig;

  @BeforeEach
  void setUp() throws IOException {
    this.mockWebServer = new MockWebServer();
    this.mockWebServer.start(65432);
    final var exchangeApiConfigItem =
        ExchangeApiConfigItem.builder().name("mock").baseUrl(this.mockWebServer.url("/").toString()).apiKey("dummyApiKey").build();
    when(this.exchangeApiConfig.defaultConfig()).thenReturn(exchangeApiConfigItem);
  }

  @AfterEach
  void tearDown() throws IOException {
    this.mockWebServer.shutdown();
  }

}
