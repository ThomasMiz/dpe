package ar.edu.itba.currencyconverter.boot;

import ar.edu.itba.currencyconverter.adapter.UniRestHttpClient;
import ar.edu.itba.currencyconverter.adapter.freecurrencyapi.FreeCurrencyExchangeApiService;
import ar.edu.itba.currencyconverter.domain.CurrencyConverter;
import ar.edu.itba.currencyconverter.domain.CurrencyExchangeService;
import ar.edu.itba.currencyconverter.domain.CurrencyType;
import ar.edu.itba.currencyconverter.domain.MonetaryValue;
import ar.edu.itba.currencyconverter.domain.usecase.CurrencyConverterImpl;
import ar.edu.itba.currencyconverter.http.HttpClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.Set;

@SpringBootApplication
public class Application {
	public static void main(String[] args) {
		final HttpClient httpClient = new UniRestHttpClient();
		final CurrencyExchangeService currencyExchangeService = new FreeCurrencyExchangeApiService(httpClient, "sgiPfh4j3aXFR3l2CnjWqdKQzxpqGn9pX5b3CUsz");
		final CurrencyConverter currencyConverter = new CurrencyConverterImpl(currencyExchangeService);

		final CurrencyType usd = new CurrencyType("USD");
		final CurrencyType eur = new CurrencyType("EUR");
		final CurrencyType jpy = new CurrencyType("JPY");


		final var convertedAmount = currencyConverter.convert(usd, Set.of(eur, jpy), new MonetaryValue("100"));
		System.out.println("Converted amount: " + convertedAmount);

		final var historicalRate = currencyConverter.convertHistorical(usd, Set.of(eur, jpy),
				LocalDate.of(2000, 1, 1), new MonetaryValue("100"));
		System.out.println("Converted amount for 2024-01-01: " + historicalRate);

		//SpringApplication.run(Application.class, args);
	}
}
