package ar.edu.itba.currencyconverter.adapter.freecurrencyapi;

import ar.edu.itba.currencyconverter.adapter.driven.FreeCurrencyExchangeApiService;
import ar.edu.itba.currencyconverter.adapter.driven.mapper.FreecurrencyHistoricalRateResponse;
import ar.edu.itba.currencyconverter.adapter.driven.mapper.FreeCurrencyExchangeRateResponse;
import ar.edu.itba.currencyconverter.config.ExchangeApiConfig;
import ar.edu.itba.currencyconverter.domain.models.CurrencyType;
import ar.edu.itba.currencyconverter.infrastructure.http.HttpClient;
import ar.edu.itba.currencyconverter.infrastructure.http.HttpResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FreeCurrencyConverterApiTest {

    @Mock
    private HttpClient mockClient;
    
    @Mock
    private ExchangeApiConfig apiConfig;

    private final CurrencyType usd = new CurrencyType("USD");
    private final CurrencyType eur = new CurrencyType("EUR");
    private final CurrencyType jpy = new CurrencyType("JPY");
    private final CurrencyType gbp = new CurrencyType("GBP");

    @BeforeEach
    void setUp() {
        when(apiConfig.getApiKey()).thenReturn("super tuki api key");
    }
    
    @Test
    void givenTheRequestFailsThenTheConversionShouldReturnEmptyRates() {
        // Given
        when(this.mockClient.get(any())).thenReturn(HttpResponse.error(FreeCurrencyExchangeRateResponse.empty(Set.of(eur, jpy)), "Error"));
        final var service = new FreeCurrencyExchangeApiService(this.mockClient, this.apiConfig);

        // When
        final var result = service.convert(usd, Set.of(eur, jpy));

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(0.0, result.get(eur).rate());
        assertEquals(0.0, result.get(jpy).rate());
    }

    @Test
    void givenValidExchangeRatesThenConversionShouldSucceed() {
        // Given
        Map<String, Double> rateData = Map.of(
                eur.getName(), 0.85,
                jpy.getName(), 110.0
        );

        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new FreeCurrencyExchangeRateResponse(rateData))
                        .statusCode(200)
                        .statusMessage("OK")
                        .build());

        final var service = new FreeCurrencyExchangeApiService(this.mockClient, this.apiConfig);

        // When
        final var result = service.convert(usd, Set.of(eur, jpy));

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(0.85, result.get(eur).rate());
        assertEquals(110.0, result.get(jpy).rate());
        assertEquals(usd, result.get(eur).fromCurrency());
        assertEquals(eur, result.get(eur).toCurrency());
    }

    @Test
    void givenSingleCurrencyExchangeRateThenConversionShouldSucceed() {
        // Given
        Map<String, Double> rateData = Map.of(
                eur.getName(), 0.85
        );

        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new FreeCurrencyExchangeRateResponse(rateData))
                        .statusCode(200)
                        .statusMessage("OK")
                        .build());

        final var service = new FreeCurrencyExchangeApiService(this.mockClient, this.apiConfig);

        // When
        final var result = service.convert(usd, Set.of(eur));

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(0.85, result.get(eur).rate());
        assertEquals(usd, result.get(eur).fromCurrency());
        assertEquals(eur, result.get(eur).toCurrency());
    }

    @Test
    void givenMultipleCurrencyExchangeRatesThenConversionShouldSucceed() {
        // Given
        Map<String, Double> rateData = Map.of(
                eur.getName(), 0.85,
                jpy.getName(), 110.0,
                gbp.getName(), 0.75
        );

        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new FreeCurrencyExchangeRateResponse(rateData))
                        .statusCode(200)
                        .statusMessage("OK")
                        .build());

        final var service = new FreeCurrencyExchangeApiService(this.mockClient, this.apiConfig);

        // When
        final var result = service.convert(usd, Set.of(eur, jpy, gbp));

        // Then
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(0.85, result.get(eur).rate());
        assertEquals(110.0, result.get(jpy).rate());
        assertEquals(0.75, result.get(gbp).rate());
    }

    @Test
    void givenTheHistoricalRequestFailsThenShouldReturnEmptyRates() {
        // Given
        LocalDate testDate = LocalDate.of(2023, 5, 15);
        when(this.mockClient.get(any())).thenReturn(HttpResponse.error(
                FreecurrencyHistoricalRateResponse.empty(usd, Set.of(eur, jpy), testDate),
                "Error"));

        final var service = new FreeCurrencyExchangeApiService(this.mockClient, this.apiConfig);

        // When
        final var result = service.historicalRate(usd, Set.of(eur, jpy), testDate);

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(0.0, result.get(eur).exchangeRate().rate());
        assertEquals(0.0, result.get(jpy).exchangeRate().rate());
        assertEquals(testDate, result.get(eur).date());
    }

    @Test
    void givenValidHistoricalRatesThenConversionShouldSucceed() {
        // Given
        LocalDate testDate = LocalDate.of(2023, 5, 15);
        String dateString = testDate.toString();

        Map<String, Map<String, Double>> historicalData = Map.of(
                dateString, Map.of(
                        eur.getName(), 0.82,
                        jpy.getName(), 105.0
                )
        );

        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new FreecurrencyHistoricalRateResponse(historicalData))
                        .statusCode(200)
                        .statusMessage("OK")
                        .build());

        final var service = new FreeCurrencyExchangeApiService(this.mockClient, this.apiConfig);

        // When
        final var result = service.historicalRate(usd, Set.of(eur, jpy), testDate);

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(0.82, result.get(eur).exchangeRate().rate());
        assertEquals(105.0, result.get(jpy).exchangeRate().rate());
        assertEquals(testDate, result.get(eur).date());
        assertEquals(usd, result.get(eur).exchangeRate().fromCurrency());
        assertEquals(eur, result.get(eur).exchangeRate().toCurrency());
    }

    @Test
    void givenSingleCurrencyHistoricalRateThenConversionShouldSucceed() {
        // Given
        LocalDate testDate = LocalDate.of(2023, 5, 15);
        String dateString = testDate.toString();

        Map<String, Map<String, Double>> historicalData = Map.of(
                dateString, Map.of(eur.getName(), 0.82)
        );

        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new FreecurrencyHistoricalRateResponse(historicalData))
                        .statusCode(200)
                        .statusMessage("OK")
                        .build());

        final var service = new FreeCurrencyExchangeApiService(this.mockClient, this.apiConfig);

        // When
        final var result = service.historicalRate(usd, Set.of(eur), testDate);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(0.82, result.get(eur).exchangeRate().rate());
        assertEquals(testDate, result.get(eur).date());
    }

    @Test
    void givenMultipleCurrencyHistoricalRatesThenConversionShouldSucceed() {
        // Given
        LocalDate testDate = LocalDate.of(2023, 5, 15);
        String dateString = testDate.toString();

        Map<String, Map<String, Double>> historicalData = Map.of(
                dateString, Map.of(
                        eur.getName(), 0.82,
                        jpy.getName(), 105.0,
                        gbp.getName(), 0.73
                )
        );

        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new FreecurrencyHistoricalRateResponse(historicalData))
                        .statusCode(200)
                        .statusMessage("OK")
                        .build());

        final var service = new FreeCurrencyExchangeApiService(this.mockClient, this.apiConfig);

        // When
        final var result = service.historicalRate(usd, Set.of(eur, jpy, gbp), testDate);

        // Then
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(0.82, result.get(eur).exchangeRate().rate());
        assertEquals(105.0, result.get(jpy).exchangeRate().rate());
        assertEquals(0.73, result.get(gbp).exchangeRate().rate());
        assertEquals(testDate, result.get(eur).date());
        assertEquals(testDate, result.get(jpy).date());
        assertEquals(testDate, result.get(gbp).date());
    }
}