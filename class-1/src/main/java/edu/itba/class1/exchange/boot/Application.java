package edu.itba.class1.exchange.boot;

import edu.itba.class1.exchange.CurrencyConverter;
import edu.itba.class1.exchange.UniRestHttpClient;

public class Application {
	public static void main(String[] args) {
		final var HttpClient = new UniRestHttpClient();
		final var currencyConverter = new CurrencyConverter(HttpClient);
		final var convertedAmount = currencyConverter.convert("USD", "EUR", 100);
		System.out.println("Converted amount: " + convertedAmount);
	}
}
