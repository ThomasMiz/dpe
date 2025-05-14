package ar.edu.itba.currencyconverter.domain.models;

public record CurrencyValue(
        MonetaryValue value,
        CurrencyType currency
) {}
