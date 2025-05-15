package ar.edu.itba.currencyconverter.domain.models;

import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

@Getter
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor
@Accessors(fluent = true)
public class ExchangeRate {
    private final CurrencyType fromCurrency;
    private final CurrencyType toCurrency;
    private final double rate;
}
