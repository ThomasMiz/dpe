package edu.itba.class1.exchange.adapter.freecurrencyapi;

import edu.itba.class1.exchange.domain.CurrencyType;
import edu.itba.class1.exchange.domain.MonetaryValue;
import edu.itba.class1.exchange.http.HttpClient;
import edu.itba.class1.exchange.http.HttpResponse;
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
class FreeCurrencyConverterApiTest {

    /*@Mock
    private HttpClient mockClient;

    private final String apiKey = "YThlMjAyNTEyMzliNmEwNGNlMTFlNWI0MjAxOTc1YzEgIC0K";

    private final CurrencyType usd = new CurrencyType("USD");
    private final CurrencyType eur = new CurrencyType("EUR");
    private final CurrencyType jpy = new CurrencyType("JPY");

    @Test
    void givenTheRequestFailsThenTheConversionShouldBeZero() {
        // Given
        when(this.mockClient.get(any())).thenReturn(HttpResponse.error(ExchangeRateResponse.empty(), "Error"));
        final var converter = new FreeCurrencyExchangeApiService(this.mockClient, apiKey);

        // When
        final var result = converter.convert(eur, usd, new MonetaryValue("100"));

        // Then
        assertThat(result, is(MonetaryValue.ZERO));
    }

    @Test
    void givenAValidConversionRateThenConversionShouldSucceed() {
        // Given
        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new ExchangeRateResponse(Map.of(usd.getName(), "102"))).statusCode(200).build());

        final var converter = new FreeCurrencyExchangeApiService(this.mockClient, apiKey);

        // When
        final var result = converter.convert(eur, usd, new MonetaryValue("100"));

        // Then
        assertThat(result, is(new MonetaryValue("10200")));
    }

    @Test
    void givenManyValidConversionRatesThenConversionShouldSucceed() {
        // Given
        when(this.mockClient.get(any()))
                .thenReturn(HttpResponse.builder()
                        .data(new ExchangeRateResponse(Map.of(usd.getName(), "102", jpy.getName(), "420"))).statusCode(200).build());

        final var converter = new FreeCurrencyExchangeApiService(this.mockClient, apiKey);

        // When
        final Map<CurrencyType, MonetaryValue> result = converter.convert(eur, Set.of(usd, jpy), new MonetaryValue("100"));

        // Then
        assertThat(result.get(usd), is(new MonetaryValue("10200")));
        assertThat(result.get(jpy), is(new MonetaryValue("42000")));
        assertThat(result.size(), is(2));
    }*/
}
