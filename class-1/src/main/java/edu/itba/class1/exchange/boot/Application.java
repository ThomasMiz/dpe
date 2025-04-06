package edu.itba.class1.exchange.boot;

import edu.itba.class1.exchange.adapter.UniRestHttpClient;
import edu.itba.class1.exchange.adapter.freecurrencyapi.FreeCurrencyExchangeApiService;
import edu.itba.class1.exchange.domain.*;
import edu.itba.class1.exchange.domain.usecase.CurrencyConverterImpl;
import edu.itba.class1.exchange.http.HttpClient;

import java.util.Set;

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
    }
}
