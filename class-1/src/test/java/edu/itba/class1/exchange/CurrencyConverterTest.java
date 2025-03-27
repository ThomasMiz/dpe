package edu.itba.class1.exchange;

import edu.itba.class1.exchange.http.HttpClient;
import edu.itba.class1.exchange.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;
import java.util.Set;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.closeTo;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CurrencyConverterTest {

    @Mock
    private HttpClient mockClient;

    @Test
    void givenTheRequestFailsThenTheConversionShouldBeZero() {
        // Given
        when(this.mockClient.get(any())).thenReturn(HttpResponse.error(ExchangeRateResponse.empty(), "Error"));
        final var converter = new CurrencyConverter(this.mockClient);

        // When
        final var result = converter.convert("EUR", "USD", 100);

        // Then
        assertThat(result, closeTo(0, 0.01));
    }

    @Test
    void givenAValidConversionRateThenConversionShouldSucceed() {
        // Given
        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new ExchangeRateResponse(Map.of("USD", 102.0))).statusCode(200).build());

        final var converter = new CurrencyConverter(this.mockClient);

        // When
        final var result = converter.convert("EUR", "USD", 100);

        // Then
        assertThat(result, closeTo(10200, 0.01));
    }

    @Test
    void givenManyValidConversionRatesThenConversionShouldSucceed() {
        // Given
        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new ExchangeRateResponse(Map.of("USD", 102.0, "JPY", 420.0))).statusCode(200).build());

        final var converter = new CurrencyConverter(this.mockClient);

        // When
        final Map<String, Double> result = converter.convert("EUR", Set.of("USD", "JPY"), 100);

        // Then
        assertThat(result.get("USD"), closeTo(10200, 0.01));
        assertThat(result.get("JPY"), closeTo(42000, 0.01));
        assertThat(result.size(), is(2));
    }
}
