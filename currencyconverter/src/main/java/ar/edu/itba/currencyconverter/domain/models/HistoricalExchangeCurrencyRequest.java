package ar.edu.itba.currencyconverter.domain.models;

import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.money.MonetaryValue;

import java.time.LocalDate;
import java.util.Set;

public record HistoricalExchangeCurrencyRequest(
        ExchangeCurrencyRequest currencyRequest,
        LocalDate date
) {
    public HistoricalExchangeCurrencyRequest(
            CurrencyType fromCurrency,
            Set<CurrencyType> toCurrencies,
            MonetaryValue amount,
            LocalDate date
    ) {
        this(new ExchangeCurrencyRequest(fromCurrency, toCurrencies, amount), date);
    }
}
