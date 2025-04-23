package ar.edu.itba.currencyconverter.domain;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

public interface CurrencyConverter {

    MonetaryValue convert(final CurrencyType fromCurrency, final CurrencyType toCurrency, final MonetaryValue amount);

    Map<CurrencyType, MonetaryValue> convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final MonetaryValue amount);

    Map<CurrencyType, MonetaryValue> convertHistorical(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final LocalDate date, final MonetaryValue amount);

    Map<CurrencyType, MoneyWithRate> convertWithRate(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final MonetaryValue amount);
}
