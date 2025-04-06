package edu.itba.class1.exchange.domain.usecase;

import edu.itba.class1.exchange.domain.*;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class CurrencyConverterImpl implements CurrencyConverter {
    private final CurrencyExchangeService currencyExchangeService;

    @Override
    public MonetaryValue convert(final CurrencyType fromCurrency, final CurrencyType toCurrency, final MonetaryValue amount) {
        return convert(fromCurrency, Set.of(toCurrency), amount).get(toCurrency);
    }

    @Override
    public Map<CurrencyType, MonetaryValue> convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final MonetaryValue amount) {
        Map<CurrencyType, ExchangeRate> exchangeRates = currencyExchangeService.convert(fromCurrency, toCurrencies);

        return toCurrencies.stream().collect(Collectors.toMap(
                c -> c,
                c -> amount.multiply(exchangeRates.get(c).rate())
        ));
    }

    @Override
    public Map<CurrencyType, MonetaryValue> convertHistorical(CurrencyType fromCurrency, Set<CurrencyType> toCurrencies, LocalDate date, MonetaryValue amount) {
        Map<CurrencyType, DatedExchangeRate> exchangeRates = currencyExchangeService.historicalRate(fromCurrency, toCurrencies, date);

        return toCurrencies.stream().collect(Collectors.toMap(
                c -> c,
                c -> amount.multiply(exchangeRates.get(c).exchangeRate().rate())
        ));
    }
}
