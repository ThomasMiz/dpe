package edu.itba.class1.exchange.boot;

import edu.itba.class1.exchange.CurrencyConverter;
import edu.itba.class1.exchange.UniRestHttpClient;

import java.util.Set;

public class Application {
	public static void main(String[] args) {
		final var httpClient = new UniRestHttpClient();
		final var currencyConverter = new CurrencyConverter(httpClient);
		final var convertedAmount = currencyConverter.convert("USD", Set.of("EUR", "JPY"), 100);
		System.out.println("Converted amount: " + convertedAmount);
	}
}
