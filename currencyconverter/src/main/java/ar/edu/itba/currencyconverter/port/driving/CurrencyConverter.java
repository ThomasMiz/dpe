package ar.edu.itba.currencyconverter.port.driving;

import ar.edu.itba.currencyconverter.domain.models.*;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

public interface CurrencyConverter {

    CurrencyConversionResult convert(final CurrencyType fromCurrency, final CurrencyType toCurrency, final MonetaryValue amount);

    CurrencyConversionResult convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final MonetaryValue amount);

    CurrencyConversionResult convertHistorical(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final LocalDate date, final MonetaryValue amount);

    // TODO: Usar tipos que retornen la información completa, pedido y metadata
    CurrencyConversionResult convertWithRate(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final MonetaryValue amount);
}
