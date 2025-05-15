package ar.edu.itba.currencyconverter.domain.models;

import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.money.CurrencyValue;

import java.time.LocalDate;
import java.util.Map;

public record CurrencyConversionResult(
        CurrencyValue fromCurrencyValue,
        Map<CurrencyType, MoneyWithRate> conversions,
        LocalDate date
) {}

