package edu.itba.class1.exchange;

import edu.itba.class1.exchange.http.HttpClient;
import edu.itba.class1.exchange.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.closeTo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CurrencyConverterTest {

	@Mock
	private HttpClient mockClient;

	@Test
	void givenTheRequestFailsThenTheConversionShouldBeZero() {
		// Given
		when(this.mockClient.get(any()))
				.thenReturn(HttpResponse.error(ExchangeRateResponse.empty(), "Error"));
		final var converter = new CurrencyConverter(this.mockClient);

		// When
		final var result = converter.convert("EUR", "USD", 100);

		// Then
		assertThat(result, closeTo(0, 0.01));
	}
}