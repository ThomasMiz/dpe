package edu.itba.class4.exchange.application.exchangerate;

import java.util.Map;
import java.util.stream.Collectors;

import edu.itba.class4.exchange.application.exchangerate.config.HttpConfiguration;
import edu.itba.class4.exchange.domain.exchangerate.ExchangeRateProvider;
import edu.itba.class4.exchange.domain.exchangerate.ExchangeRateResponse;
import edu.itba.class4.exchange.domain.exchangerate.HistoricalExchangeRateRequest;
import edu.itba.class4.exchange.domain.exchangerate.HistoricalExchangeRateResponse;
import edu.itba.class4.exchange.domain.exchangerate.LatestExchangeRateRequest;
import edu.itba.class4.exchange.domain.money.Currency;
import edu.itba.class4.exchange.http.HttpClient;
import edu.itba.class4.exchange.http.HttpRequest;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class HttpExchangeRateProvider implements ExchangeRateProvider {

  private final HttpClient httpClient;

  @Override
  public ExchangeRateResponse getExchangeRate(final LatestExchangeRateRequest request) {
    final var baseUrl = HttpConfiguration.getBaseURL();
    final var currencies = request.targetCurrencies().stream().map(Currency::toString).collect(Collectors.joining(","));
    final var response = this.httpClient
        .get(HttpRequest.<ExchangeRateResponse>builder().endpoint(baseUrl)
                 .headers(this.getHeaders())
                 .params(Map.of("base_currency", request.baseCurrency().toString(),
                                "currencies", currencies))
                 .responseType(ExchangeRateResponse.class).onError(ExchangeRateResponse.empty()).build());

    return response.data();
  }

  private Map<String, String> getHeaders() {
    final var apiKey = HttpConfiguration.getApiKey();
    return Map.of("accept",
                  "application/json",
                  "apikey",
                  apiKey);
  }

  @Override
  public HistoricalExchangeRateResponse getHistoricalExchangeRate(final HistoricalExchangeRateRequest request) {
    final var baseUrl = HttpConfiguration.getBaseURL();
    final var currencies = request.targetCurrencies().stream().map(Currency::toString).collect(Collectors.joining(","));
    final var response = this.httpClient
        .get(HttpRequest.<HistoricalExchangeRateResponse>builder().endpoint(baseUrl)
                 .headers(this.getHeaders())
                 .params(Map.of("base_currency", request.baseCurrency().toString(),
                                "currencies", currencies))
                 .responseType(HistoricalExchangeRateResponse.class).onError(HistoricalExchangeRateResponse.empty()).build());

    return response.data();
  }

}
