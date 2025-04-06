package edu.itba.class1.exchange.adapter.freecurrencyapi;

import edu.itba.class1.exchange.domain.CurrencyType;
import edu.itba.class1.exchange.domain.ExchangeRate;
import lombok.AllArgsConstructor;
import lombok.Setter;

import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

@Setter
@AllArgsConstructor
public class ExchangeRateResponse {
    private Map<String, Double> data;

    public static ExchangeRateResponse empty(final CurrencyType fromCurrency, final Collection<CurrencyType> toCurrencies) {
        return new ExchangeRateResponse(toCurrencies.stream().collect(Collectors.toMap(
                CurrencyType::getName,
                ct -> 0.0
        )));
    }

    Map<CurrencyType, ExchangeRate> toDomain(final CurrencyType fromCurrency) {
        return data.keySet().stream().map(CurrencyType::new).collect(Collectors.toMap(
                ct -> ct,
                ct -> new ExchangeRate(fromCurrency, ct, data.get(ct.getName()))
        ));
    }
}
