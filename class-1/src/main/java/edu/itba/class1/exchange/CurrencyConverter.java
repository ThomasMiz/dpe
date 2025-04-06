package edu.itba.class1.exchange;

import edu.itba.class1.exchange.http.HttpClient;
import edu.itba.class1.exchange.http.HttpRequest;
import edu.itba.class1.money.MonetaryValue;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class CurrencyConverter {
    private final HttpClient httpClient;

    public MonetaryValue convert(final String fromCurrency, final String toCurrency, final MonetaryValue amount) {
        return convert(fromCurrency, Set.of(toCurrency), amount).get(toCurrency);
    }

    public Map<String, MonetaryValue> convert(final String fromCurrency, final Set<String> toCurrencies, final MonetaryValue amount) {
        final var exchangeRate = this.getExchangeRate(fromCurrency, toCurrencies);

        return toCurrencies.stream().collect(Collectors.toMap(
                c -> c,
                c -> makeConversion(exchangeRate.getExchange(c), amount)
        ));
    }

    private ExchangeRateResponse getExchangeRate(final String fromCurrency, final Set<String> toCurrencies) {
        String currenciesCsv = String.join(",", toCurrencies);
        final var response = this.httpClient
                .get(HttpRequest.<ExchangeRateResponse>builder().endpoint("https://api.freecurrencyapi.com/v1/latest")
                        .headers(Map.of("accept", "application/json", "apikey",
                                "fca_live_tMQ4oYRmk8T587mrTdOFbTREYXjqCLRkXwJUS4C6"))
                        .params(Map.of("base_currency", fromCurrency, "currencies", currenciesCsv))
                        .responseType(ExchangeRateResponse.class).onError(ExchangeRateResponse.empty()).build());

        return response.data();
    }

    private MonetaryValue makeConversion(final MonetaryValue exchangeRate, final MonetaryValue amount) {
        return amount.multiply(exchangeRate);
    }
}
