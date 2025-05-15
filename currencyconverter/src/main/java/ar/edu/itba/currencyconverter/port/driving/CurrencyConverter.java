package ar.edu.itba.currencyconverter.port.driving;

import ar.edu.itba.currencyconverter.domain.models.CurrencyConversionResult;
import ar.edu.itba.currencyconverter.domain.models.CurrencyType;
import ar.edu.itba.currencyconverter.domain.models.ExchangeCurrencyRequest;
import ar.edu.itba.currencyconverter.domain.models.MonetaryValue;

import java.time.LocalDate;
import java.util.Set;

public interface CurrencyConverter {

    CurrencyConversionResult convert(ExchangeCurrencyRequest request);

    CurrencyConversionResult convertHistorical(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final LocalDate date, final MonetaryValue amount);
}
