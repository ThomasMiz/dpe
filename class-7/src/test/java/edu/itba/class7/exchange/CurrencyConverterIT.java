package edu.itba.class7.exchange;

import static edu.itba.class7.exchange.mock.JsonFileReader.readJsonFile;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import edu.itba.class7.exchange.application.exchangerate.HttpExchangeRateProvider;
import edu.itba.class7.exchange.application.exchangerate.UniRestHttpClient;
import edu.itba.class7.exchange.application.usecase.CurrencyConverter;
import edu.itba.class7.exchange.domain.money.Currency;
import edu.itba.class7.exchange.domain.money.MoneyAmount;
import okhttp3.mockwebserver.MockResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {CurrencyConverter.class, HttpExchangeRateProvider.class, UniRestHttpClient.class})
class CurrencyConverterIT extends IntegrationTest {

  @Autowired
  private CurrencyConverter currencyConverter;

  @Test
  void givenTheRequestFailsThenTheConversionShouldBeZero() {
    this.mockWebServer.enqueue(
        new MockResponse()
            .setResponseCode(200)
            .setHeader("Content-Type", "application/json")
            .setBody(readJsonFile("one_currency_response.json")));

    final var moneyAmount = MoneyAmount.create(Currency.EUR, 100);
    final var result = currencyConverter.convert(moneyAmount, Currency.USD);
    assertThat(result, is(MoneyAmount.create(Currency.USD, 10200)));
  }
}
