package edu.itba.class1.exchange.boot;

import edu.itba.class1.exchange.CurrencyConverter;
import edu.itba.class1.exchange.UniRestHttpClient;
import edu.itba.class1.money.MonetaryValue;

import java.util.Set;

public class Application {
	public static void main(String[] args) {
		// apikey = sgiPfh4j3aXFR3l2CnjWqdKQzxpqGn9pX5b3CUsz
		final var httpClient = new UniRestHttpClient();
		final var currencyConverter = new CurrencyConverter(httpClient);
		final var convertedAmount = currencyConverter.convert("USD", Set.of("EUR", "JPY"), new MonetaryValue("100"));
		System.out.println("Converted amount: " + convertedAmount);
	}
}
