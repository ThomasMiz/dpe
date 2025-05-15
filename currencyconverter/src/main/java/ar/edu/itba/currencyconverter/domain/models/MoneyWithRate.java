package ar.edu.itba.currencyconverter.domain.models;

import ar.edu.itba.currencyconverter.domain.money.MonetaryValue;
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
public class MoneyWithRate {
    private final MonetaryValue amount;
    private final double rate;
}
