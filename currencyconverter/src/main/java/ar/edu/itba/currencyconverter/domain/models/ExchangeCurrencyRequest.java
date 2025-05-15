package ar.edu.itba.currencyconverter.domain.models;

import java.util.Set;

public record ExchangeCurrencyRequest(
        CurrencyType fromCurrency,
        Set<CurrencyType> toCurrencies,
        MonetaryValue amount
) {}
