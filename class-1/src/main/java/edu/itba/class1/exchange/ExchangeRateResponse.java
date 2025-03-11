package edu.itba.class1.exchange;

import java.util.Map;

import lombok.Setter;

@Setter
class ExchangeRateResponse {
	private Map<String, Double> data;

	public static ExchangeRateResponse empty() {
		return new ExchangeRateResponse() {
			@Override
			public double getExchange(String toCurrency) {
				return 0;
			}
		};
	}

	public double getExchange(final String toCurrency) {
		return this.data.get(toCurrency);
	}
}
