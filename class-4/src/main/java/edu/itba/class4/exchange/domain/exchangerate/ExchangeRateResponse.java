package edu.itba.class4.exchange.domain.exchangerate;

import edu.itba.class4.exchange.domain.money.Currency;
import lombok.AllArgsConstructor;

import java.util.Map;

@AllArgsConstructor
public class ExchangeRateResponse {
	private Map<Currency, Double> data;

	public static ExchangeRateResponse empty() {
		return new ExchangeRateResponse(Map.of()) {
			@Override
			public double getExchange(Currency toCurrency) {
				return 0;
			}
		};
	}

	public double getExchange(final Currency toCurrency) {
		return this.data.getOrDefault(toCurrency, 0.0);
	}
}
