package ar.edu.itba.currencyconverter.domain;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

public interface CurrencyExchangeService {

    Map<CurrencyType, ExchangeRate> convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies);

    Map<CurrencyType, DatedExchangeRate> historicalRate(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final LocalDate date);
}
