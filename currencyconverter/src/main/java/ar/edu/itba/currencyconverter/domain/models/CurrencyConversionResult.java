package ar.edu.itba.currencyconverter.domain.models;

import java.time.LocalDate;
import java.util.Map;

public record CurrencyConversionResult(
        CurrencyValue fromCurrencyValue,
        Map<CurrencyType, MoneyWithRate> conversions,
        LocalDate date
) {}

