package edu.itba.class1.exchange.adapter.freecurrencyapi;

import edu.itba.class1.exchange.domain.CurrencyType;
import edu.itba.class1.exchange.domain.MonetaryValue;
import lombok.AllArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Setter
@AllArgsConstructor
class ExchangeRateResponse {
    private Map<String, String> data;

    public static ExchangeRateResponse empty() {
        return new ExchangeRateResponse(Map.of()) {
            @Override
            public MonetaryValue getExchange(CurrencyType toCurrency) {
                return MonetaryValue.ZERO;
            }
        };
    }

    public MonetaryValue getExchange(final CurrencyType toCurrency) {
        return new MonetaryValue(this.data.get(toCurrency.getName()));
    }
}
