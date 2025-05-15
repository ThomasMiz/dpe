package ar.edu.itba.currencyconverter.domain.models;

import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.money.MonetaryValue;

import java.util.Set;

public record ExchangeCurrencyRequest(
        CurrencyType fromCurrency,
        Set<CurrencyType> toCurrencies,
        MonetaryValue amount
) {}
