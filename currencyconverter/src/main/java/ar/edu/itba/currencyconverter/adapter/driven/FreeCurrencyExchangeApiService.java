package ar.edu.itba.currencyconverter.adapter.driven;

import ar.edu.itba.currencyconverter.adapter.driven.mapper.ExchangeRateResponse;
import ar.edu.itba.currencyconverter.config.ExchangeApiConfig;
import ar.edu.itba.currencyconverter.domain.models.CurrencyType;
import ar.edu.itba.currencyconverter.domain.models.DatedExchangeRate;
import ar.edu.itba.currencyconverter.domain.models.ExchangeRate;
import ar.edu.itba.currencyconverter.infrastructure.http.HttpClient;
import ar.edu.itba.currencyconverter.infrastructure.http.HttpRequest;
import ar.edu.itba.currencyconverter.infrastructure.http.HttpResponse;
import ar.edu.itba.currencyconverter.port.driven.CurrencyExchangeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class FreeCurrencyExchangeApiService implements CurrencyExchangeService {
    private final HttpClient httpClient;
    private final ExchangeApiConfig apiConfig;

    public Map<CurrencyType, ExchangeRate> convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies) {
        String currenciesCsv = toCurrencies.stream().map(CurrencyType::getName).collect(Collectors.joining(","));

        HttpRequest<ExchangeRateResponse> request = HttpRequest.<ExchangeRateResponse>builder()
                .endpoint("https://api.freecurrencyapi.com/v1/latest")
                .headers(Map.of("accept", "application/json", "apikey", apiConfig.getApiKey()))
                .params(Map.of("base_currency", fromCurrency.getName(), "currencies", currenciesCsv))
                .responseType(ExchangeRateResponse.class)
                .onError(ExchangeRateResponse.empty(toCurrencies))
                .build();

        final HttpResponse<ExchangeRateResponse> response = this.httpClient.get(request);
        return response.data().toDomain(fromCurrency);
    }

    public Map<CurrencyType, DatedExchangeRate> historicalRate(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final LocalDate date) {
        String currenciesCsv = toCurrencies.stream().map(CurrencyType::getName).collect(Collectors.joining(","));

        HttpRequest<HistoricalRateResponse> request = HttpRequest.<HistoricalRateResponse>builder()
                .endpoint("https://api.freecurrencyapi.com/v1/historical")
                .headers(Map.of("accept", "application/json", "apikey", apiConfig.getApiKey()))
                .params(Map.of("base_currency", fromCurrency.getName(), "currencies", currenciesCsv, "date", date.toString()))
                .responseType(HistoricalRateResponse.class)
                .onError(HistoricalRateResponse.empty(fromCurrency, toCurrencies, date))
                .build();

        final HttpResponse<HistoricalRateResponse> response = this.httpClient.get(request);
        return response.data().toDomain(fromCurrency);
    }
}
