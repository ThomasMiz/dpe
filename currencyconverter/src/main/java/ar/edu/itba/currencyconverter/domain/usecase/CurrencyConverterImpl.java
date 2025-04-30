package ar.edu.itba.currencyconverter.domain.usecase;

import ar.edu.itba.currencyconverter.domain.models.*;
import ar.edu.itba.currencyconverter.port.driving.CurrencyConverter;
import ar.edu.itba.currencyconverter.port.driven.CurrencyExchangeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
public class CurrencyConverterImpl implements CurrencyConverter {
    private final CurrencyExchangeService currencyExchangeService;

    @Override
    public CurrencyConversionResult convert(final CurrencyType fromCurrency, final CurrencyType toCurrency, final MonetaryValue amount) {
        return convert(fromCurrency, Set.of(toCurrency), amount);
    }

    @Override
    public CurrencyConversionResult convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final MonetaryValue amount) {
        return convertWithRate(fromCurrency, toCurrencies, amount);
    }

    @Override
    public CurrencyConversionResult convertHistorical(CurrencyType fromCurrency, Set<CurrencyType> toCurrencies, LocalDate date, MonetaryValue amount) {
        Map<CurrencyType, DatedExchangeRate> exchangeRates = currencyExchangeService.historicalRate(fromCurrency, toCurrencies, date);

        final var toCurrenciesResult = toCurrencies.stream()
                .collect(Collectors.toMap(c -> c, c -> new MoneyWithRate(new CurrencyValue(amount.multiply(exchangeRates.get(c).exchangeRate().rate()), c), exchangeRates.get(c).exchangeRate().rate())));

        final var fromCurrencyValue = new CurrencyValue(amount, fromCurrency);

        return new CurrencyConversionResult(fromCurrencyValue, toCurrenciesResult, date);
    }

    @Override
    public CurrencyConversionResult convertWithRate(CurrencyType fromCurrency, Set<CurrencyType> toCurrencies, MonetaryValue amount) {
        Map<CurrencyType, ExchangeRate> exchangeRates = currencyExchangeService.convert(fromCurrency, toCurrencies);

        final var toCurrenciesResult = toCurrencies.stream()
                .collect(Collectors.toMap(c -> c, c -> new MoneyWithRate(new CurrencyValue(amount.multiply(exchangeRates.get(c).rate()), c), exchangeRates.get(c).rate())));

        final var fromCurrencyValue = new CurrencyValue(amount, fromCurrency);

        return new CurrencyConversionResult(fromCurrencyValue, toCurrenciesResult, LocalDate.now());
    }
}
