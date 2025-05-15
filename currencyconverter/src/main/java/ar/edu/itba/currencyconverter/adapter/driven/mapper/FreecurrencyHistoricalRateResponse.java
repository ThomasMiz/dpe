package ar.edu.itba.currencyconverter.adapter.driven.mapper;

import ar.edu.itba.currencyconverter.domain.models.CurrencyType;
import ar.edu.itba.currencyconverter.domain.models.DatedExchangeRate;
import ar.edu.itba.currencyconverter.domain.models.ExchangeRate;
import lombok.AllArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

@Setter
@AllArgsConstructor
public class FreecurrencyHistoricalRateResponse {
    private Map<String, Map<String, Double>> data;

    public static FreecurrencyHistoricalRateResponse empty(final CurrencyType fromCurrency, final Collection<CurrencyType> toCurrencies, final LocalDate date) {
        return new FreecurrencyHistoricalRateResponse(Map.of(date.toString(), toCurrencies.stream().collect(Collectors.toMap(
                CurrencyType::getName,
                ct -> 0.0
        ))));
    }

    public Map<CurrencyType, DatedExchangeRate> toDomain(final CurrencyType fromCurrency) {
        String dateString = data.keySet().iterator().next();
        LocalDate date = LocalDate.parse(dateString);
        Map<String, Double> exchangeRates = data.get(dateString);

        return exchangeRates.keySet().stream().map(CurrencyType::new).collect(Collectors.toMap(
                ct -> ct,
                ct -> new DatedExchangeRate(new ExchangeRate(fromCurrency, ct, exchangeRates.get(ct.getName())), date)
        ));
    }
}
