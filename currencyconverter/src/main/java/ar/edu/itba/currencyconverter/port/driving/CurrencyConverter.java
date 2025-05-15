package ar.edu.itba.currencyconverter.port.driving;

import ar.edu.itba.currencyconverter.domain.models.CurrencyConversionResult;
import ar.edu.itba.currencyconverter.domain.models.HistoricalExchangeCurrencyRequest;
import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.models.ExchangeCurrencyRequest;
import ar.edu.itba.currencyconverter.domain.money.MonetaryValue;

import java.time.LocalDate;
import java.util.Set;

public interface CurrencyConverter {

    CurrencyConversionResult convert(ExchangeCurrencyRequest request);

    CurrencyConversionResult convertHistorical(HistoricalExchangeCurrencyRequest request);
}
