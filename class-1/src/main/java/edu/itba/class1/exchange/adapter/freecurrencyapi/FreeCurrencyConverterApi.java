package edu.itba.class1.exchange.adapter.freecurrencyapi;

import edu.itba.class1.exchange.domain.CurrencyConverter;
import edu.itba.class1.exchange.domain.CurrencyType;
import edu.itba.class1.exchange.domain.MonetaryValue;
import edu.itba.class1.exchange.http.HttpClient;
import edu.itba.class1.exchange.http.HttpRequest;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class FreeCurrencyConverterApi implements CurrencyConverter {
    private final HttpClient httpClient;
    private final String apiKey;

    public MonetaryValue convert(final CurrencyType fromCurrency, final CurrencyType toCurrency, final MonetaryValue amount) {
        return convert(fromCurrency, Set.of(toCurrency), amount).get(toCurrency);
    }

    public Map<CurrencyType, MonetaryValue> convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final MonetaryValue amount) {
        final ExchangeRateResponse exchangeRate = this.getExchangeRate(fromCurrency, toCurrencies);

        return toCurrencies.stream().collect(Collectors.toMap(
                c -> c,
                c -> makeConversion(exchangeRate.getExchange(c), amount)
        ));
    }

    private ExchangeRateResponse getExchangeRate(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies) {
        String currenciesCsv = toCurrencies.stream().map(CurrencyType::getName).collect(Collectors.joining(","));

        final var response = this.httpClient
                .get(HttpRequest.<ExchangeRateResponse>builder().endpoint("https://api.freecurrencyapi.com/v1/latest")
                        .headers(Map.of("accept", "application/json", "apikey", apiKey))
                        .params(Map.of("base_currency", fromCurrency.getName(), "currencies", currenciesCsv))
                        .responseType(ExchangeRateResponse.class)
                        .onError(ExchangeRateResponse.empty()).build());

        return response.data();
    }

    private MonetaryValue makeConversion(final MonetaryValue exchangeRate, final MonetaryValue amount) {
        return amount.multiply(exchangeRate);
    }
}
