package ar.edu.itba.currencyconverter.adapter.driven;

import ar.edu.itba.currencyconverter.adapter.driven.mapper.FreeCurrencyExchangeRateResponse;
import ar.edu.itba.currencyconverter.adapter.driven.mapper.FreecurrencyHistoricalRateResponse;
import ar.edu.itba.currencyconverter.config.ExchangeApiConfig;
import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.models.DatedExchangeRate;
import ar.edu.itba.currencyconverter.domain.models.ExchangeRate;
import ar.edu.itba.currencyconverter.infrastructure.http.HttpClient;
import ar.edu.itba.currencyconverter.infrastructure.http.HttpRequest;
import ar.edu.itba.currencyconverter.infrastructure.http.HttpResponse;
import ar.edu.itba.currencyconverter.port.driven.CurrencyExchangeServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class FreeCurrencyExchangeApiService implements CurrencyExchangeServicePort {
    private final HttpClient httpClient;
    private final ExchangeApiConfig apiConfig;

    public Map<CurrencyType, ExchangeRate> convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies) {
        String currenciesCsv = toCurrencies.stream().map(CurrencyType::getName).collect(Collectors.joining(","));

        HttpRequest<FreeCurrencyExchangeRateResponse> request = HttpRequest.<FreeCurrencyExchangeRateResponse>builder()
                .endpoint(apiConfig.getUrl() + "/latest")
                .headers(Map.of("accept", "application/json", "apikey", apiConfig.getApiKey()))
                .params(Map.of("base_currency", fromCurrency.getName(), "currencies", currenciesCsv))
                .responseType(FreeCurrencyExchangeRateResponse.class)
                .onError(FreeCurrencyExchangeRateResponse.empty(toCurrencies))
                .build();

        final HttpResponse<FreeCurrencyExchangeRateResponse> response = this.httpClient.get(request);
        return response.data().toDomain(fromCurrency);
    }

    public Map<CurrencyType, DatedExchangeRate> historicalRate(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final LocalDate date) {
        String currenciesCsv = toCurrencies.stream().map(CurrencyType::getName).collect(Collectors.joining(","));

        HttpRequest<FreecurrencyHistoricalRateResponse> request = HttpRequest.<FreecurrencyHistoricalRateResponse>builder()
                .endpoint(apiConfig.getUrl() + "/historical")
                .headers(Map.of("accept", "application/json", "apikey", apiConfig.getApiKey()))
                .params(Map.of("base_currency", fromCurrency.getName(), "currencies", currenciesCsv, "date", date.toString()))
                .responseType(FreecurrencyHistoricalRateResponse.class)
                .onError(FreecurrencyHistoricalRateResponse.empty(fromCurrency, toCurrencies, date))
                .build();

        final HttpResponse<FreecurrencyHistoricalRateResponse> response = this.httpClient.get(request);
        return response.data().toDomain(fromCurrency);
    }
}
