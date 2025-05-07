package edu.itba.class4.exchange;

import static edu.itba.class4.exchange.mock.JsonFileReader.readJsonFile;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import edu.itba.class4.exchange.application.exchangerate.HttpExchangeRateProvider;
import edu.itba.class4.exchange.application.exchangerate.UniRestHttpClient;
import edu.itba.class4.exchange.application.usecase.CurrencyConverter;
import edu.itba.class4.exchange.domain.money.Currency;
import edu.itba.class4.exchange.domain.money.MoneyAmount;
import java.io.IOException;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CurrencyConverterIT {
  private MockWebServer mockWebServer;

  @BeforeEach
  void setUp() throws IOException {
    this.mockWebServer = new MockWebServer();
    this.mockWebServer.start(65432);
  }

  @AfterEach
  void tearDown() throws IOException {
    this.mockWebServer.shutdown();
  }

  @Test
  void givenTheRequestFailsThenTheConversionShouldBeZero() {
    this.mockWebServer.enqueue(
        new MockResponse()
            .setResponseCode(200)
            .setHeader("Content-Type", "application/json")
            .setBody(readJsonFile("one_currency_response.json")));
    final var currencyConverter =
        new CurrencyConverter(new HttpExchangeRateProvider(new UniRestHttpClient()));
    final var moneyAmount = MoneyAmount.create(Currency.EUR, 100);
    final var result = currencyConverter.convert(moneyAmount, Currency.USD);
    assertThat(result, is(MoneyAmount.create(Currency.USD, 10200)));
  }
}
