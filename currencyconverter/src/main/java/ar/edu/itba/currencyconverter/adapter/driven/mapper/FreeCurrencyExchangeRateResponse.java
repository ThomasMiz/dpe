package ar.edu.itba.currencyconverter.adapter.driven.mapper;

import ar.edu.itba.currencyconverter.domain.models.CurrencyType;
import ar.edu.itba.currencyconverter.domain.models.ExchangeRate;
import lombok.AllArgsConstructor;
import lombok.Setter;

import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

@Setter
@AllArgsConstructor
public class FreeCurrencyExchangeRateResponse {
    private Map<String, Double> data;

    public static FreeCurrencyExchangeRateResponse empty(final Collection<CurrencyType> toCurrencies) {
        return new FreeCurrencyExchangeRateResponse(toCurrencies.stream().collect(Collectors.toMap(
                CurrencyType::getName,
                ct -> 0.0
        )));
    }

    public Map<CurrencyType, ExchangeRate> toDomain(final CurrencyType fromCurrency) {
        return data.keySet().stream().map(CurrencyType::new).collect(Collectors.toMap(
                ct -> ct,
                ct -> new ExchangeRate(fromCurrency, ct, data.get(ct.getName()))
        ));
    }
}
