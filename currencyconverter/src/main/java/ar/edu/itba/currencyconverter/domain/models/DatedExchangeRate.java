package ar.edu.itba.currencyconverter.domain.models;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.time.LocalDate;

@Getter
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor
@Accessors(fluent = true)
public class DatedExchangeRate {
    private final ExchangeRate exchangeRate;
    private final LocalDate date;
}
