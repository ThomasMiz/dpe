package edu.itba.class1.exchange.domain.usecase;

import edu.itba.class1.exchange.domain.*;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class CurrencyConverterImpl implements CurrencyConverter {
    private final CurrencyExchangeService currencyExchangeService;

    public MonetaryValue convert(final CurrencyType fromCurrency, final CurrencyType toCurrency, final MonetaryValue amount) {
        return convert(fromCurrency, Set.of(toCurrency), amount).get(toCurrency);
    }

    public Map<CurrencyType, MonetaryValue> convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final MonetaryValue amount) {
        Map<CurrencyType, ExchangeRate> exchangeRates = currencyExchangeService.convert(fromCurrency, toCurrencies);

        return toCurrencies.stream().collect(Collectors.toMap(
                c -> c,
                c -> amount.multiply(exchangeRates.get(c).getExchangeRate())
        ));
    }
}
