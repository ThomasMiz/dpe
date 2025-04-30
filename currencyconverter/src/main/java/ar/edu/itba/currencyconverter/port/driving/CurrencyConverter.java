package ar.edu.itba.currencyconverter.port.driving;

import ar.edu.itba.currencyconverter.domain.models.CurrencyType;
import ar.edu.itba.currencyconverter.domain.models.MonetaryValue;
import ar.edu.itba.currencyconverter.domain.models.MoneyWithRate;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

public interface CurrencyConverter {

    MonetaryValue convert(final CurrencyType fromCurrency, final CurrencyType toCurrency, final MonetaryValue amount);

    Map<CurrencyType, MonetaryValue> convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final MonetaryValue amount);

    Map<CurrencyType, MonetaryValue> convertHistorical(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final LocalDate date, final MonetaryValue amount);

    // TODO: Usar tipos que retornen la información completa, pedido y metadata
    Map<CurrencyType, MoneyWithRate> convertWithRate(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final MonetaryValue amount);
}
