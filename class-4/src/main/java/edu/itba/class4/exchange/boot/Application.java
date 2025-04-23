package edu.itba.class4.exchange.boot;

import edu.itba.class4.exchange.application.exchangerate.HttpExchangeRateProvider;
import edu.itba.class4.exchange.application.usecase.CurrencyConverter;
import edu.itba.class4.exchange.application.exchangerate.UniRestHttpClient;
import edu.itba.class4.exchange.domain.money.MoneyAmount;

import static edu.itba.class4.exchange.domain.money.Currency.EUR;
import static edu.itba.class4.exchange.domain.money.Currency.USD;

public class Application {
	public static void main(String[] args) {
		final var httpClient = new UniRestHttpClient();
		final var exchangeRateProvider = new HttpExchangeRateProvider(httpClient);
		final var currencyConverter = new CurrencyConverter(exchangeRateProvider);
		final var convertedAmount = currencyConverter.convert(MoneyAmount.create(EUR, 100), USD);
		System.out.println("Converted amount: " + convertedAmount);
	}
}
