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
    public MonetaryValue convert(final CurrencyType fromCurrency, final CurrencyType toCurrency, final MonetaryValue amount) {
        return convert(fromCurrency, Set.of(toCurrency), amount).get(toCurrency);
    }

    @Override
    public Map<CurrencyType, MonetaryValue> convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies, final MonetaryValue amount) {
        return convertWithRate(fromCurrency, toCurrencies, amount).entrySet().stream().collect(Collectors.toMap(
                Map.Entry::getKey,
                entry -> entry.getValue().amount()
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

    @Override
    public Map<CurrencyType, MoneyWithRate> convertWithRate(CurrencyType fromCurrency, Set<CurrencyType> toCurrencies, MonetaryValue amount) {
        Map<CurrencyType, ExchangeRate> exchangeRates = currencyExchangeService.convert(fromCurrency, toCurrencies);

        return toCurrencies.stream().collect(Collectors.toMap(
                c -> c,
                c -> new MoneyWithRate(amount.multiply(exchangeRates.get(c).rate()), exchangeRates.get(c).rate())
        ));
    }
}
