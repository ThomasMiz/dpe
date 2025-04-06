package edu.itba.class1.exchange.domain;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@Getter
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor
public class ExchangeRate {
    private final CurrencyType fromCurrency;
    private final CurrencyType toCurrency;
    private final double exchangeRate;
}
