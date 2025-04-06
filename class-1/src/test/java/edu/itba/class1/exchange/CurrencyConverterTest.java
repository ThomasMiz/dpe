package edu.itba.class1.exchange;

import edu.itba.class1.exchange.http.HttpClient;
import edu.itba.class1.exchange.http.HttpResponse;
import edu.itba.class1.money.MonetaryValue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;
import java.util.Set;

import static org.hamcrest.MatcherAssert.assertThat;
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
        final var result = converter.convert("EUR", "USD", new MonetaryValue("100"));

        // Then
        assertThat(result, is(MonetaryValue.ZERO));
    }

    @Test
    void givenAValidConversionRateThenConversionShouldSucceed() {
        // Given
        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new ExchangeRateResponse(Map.of("USD", new MonetaryValue("102")))).statusCode(200).build());

        final var converter = new CurrencyConverter(this.mockClient);

        // When
        final var result = converter.convert("EUR", "USD", new MonetaryValue("100"));

        // Then
        assertThat(result, is(new MonetaryValue("10200")));
    }

    @Test
    void givenManyValidConversionRatesThenConversionShouldSucceed() {
        // Given
        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new ExchangeRateResponse(Map.of("USD", new MonetaryValue("102"), "JPY", new MonetaryValue("420")))).statusCode(200).build());

        final var converter = new CurrencyConverter(this.mockClient);

        // When
        final Map<String, MonetaryValue> result = converter.convert("EUR", Set.of("USD", "JPY"), new MonetaryValue("100"));

        // Then
        assertThat(result.get("USD"), is(new MonetaryValue("10200")));
        assertThat(result.get("JPY"), is(new MonetaryValue("42000")));
        assertThat(result.size(), is(2));
    }
}
