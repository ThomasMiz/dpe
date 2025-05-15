package ar.edu.itba.currencyconverter.domain.usecase;

import ar.edu.itba.currencyconverter.domain.models.*;
import ar.edu.itba.currencyconverter.port.driven.CurrencyExchangeService;
import ar.edu.itba.currencyconverter.port.driving.CurrencyConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
public class CurrencyConverterImpl implements CurrencyConverter {
    private final CurrencyExchangeService currencyExchangeService;

    @Override
    public CurrencyConversionResult convert(ExchangeCurrencyRequest request) {
        Map<CurrencyType, ExchangeRate> exchangeRates = currencyExchangeService.convert(request.fromCurrency(), request.toCurrencies());

        MonetaryValue amount = request.amount();
        final var toCurrenciesResult = request.toCurrencies().stream().collect(Collectors.toMap(
                c -> c,
                c -> new MoneyWithRate(amount.multiply(exchangeRates.get(c).rate()), exchangeRates.get(c).rate()))
        );

        final var fromCurrencyValue = new CurrencyValue(amount, request.fromCurrency());

        return new CurrencyConversionResult(fromCurrencyValue, toCurrenciesResult, LocalDate.now());
    }

    @Override
    public CurrencyConversionResult convertHistorical(CurrencyType fromCurrency, Set<CurrencyType> toCurrencies, LocalDate date, MonetaryValue amount) {
        Map<CurrencyType, DatedExchangeRate> exchangeRates = currencyExchangeService.historicalRate(fromCurrency, toCurrencies, date);

        final var toCurrenciesResult = toCurrencies.stream().collect(Collectors.toMap(
                c -> c,
                c -> new MoneyWithRate(amount.multiply(exchangeRates.get(c).exchangeRate().rate()), exchangeRates.get(c).exchangeRate().rate()))
        );

        final var fromCurrencyValue = new CurrencyValue(amount, fromCurrency);

        return new CurrencyConversionResult(fromCurrencyValue, toCurrenciesResult, date);
    }
}
