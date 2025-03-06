package edu.itba.class1.exchange;

import edu.itba.class1.exchange.http.HttpClient;
import edu.itba.class1.exchange.http.HttpRequest;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@RequiredArgsConstructor
public class CurrencyConverter {
	private final HttpClient httpClient;

	public double convert(final String fromCurrency, final String toCurrency, final double amount) {
		final var exchangeRate = this.getExchangeRate(fromCurrency, toCurrency);
		return this.makeConversion(exchangeRate.getExchange(toCurrency), amount);
	}

	private ExchangeRateResponse getExchangeRate(final String fromCurrency, final String toCurrency) {
		final var response = this.httpClient
				.get(HttpRequest.<ExchangeRateResponse>builder().endpoint("https://api.freecurrencyapi.com/v1/latest")
						.headers(Map.of("accept", "application/json", "apikey",
								"fca_live_tMQ4oYRmk8T587mrTdOFbTREYXjqCLRkXwJUS4C6"))
						.params(Map.of("base_currency", fromCurrency, "currencies", toCurrency))
						.responseType(ExchangeRateResponse.class).onError(ExchangeRateResponse.empty()).build());

		return response.data();
	}

	private double makeConversion(final double exchangeRate, final double amount) {
		return amount * exchangeRate;
	}

}
