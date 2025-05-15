package ar.edu.itba.currencyconverter.domain.money;

public record CurrencyValue(
        MonetaryValue value,
        CurrencyType currency
) {}
