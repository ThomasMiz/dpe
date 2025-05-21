package ar.edu.itba.currencyconverter.port.driven;

import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.models.DatedExchangeRate;
import ar.edu.itba.currencyconverter.domain.models.ExchangeRate;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

public interface CurrencyExchangeServicePort {

    Map<CurrencyType, ExchangeRate> convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies);

    Map<CurrencyType, DatedExchangeRate> historicalRate(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final LocalDate date);
}
