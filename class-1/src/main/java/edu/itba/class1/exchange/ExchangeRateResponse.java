package edu.itba.class1.exchange;

import edu.itba.class1.money.MonetaryValue;
import lombok.AllArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Setter
@AllArgsConstructor
class ExchangeRateResponse {
    private Map<String, MonetaryValue> data;

    public static ExchangeRateResponse empty() {
        return new ExchangeRateResponse(Map.of()) {
            @Override
            public MonetaryValue getExchange(String toCurrency) {
                return MonetaryValue.ZERO;
            }
        };
    }

    public MonetaryValue getExchange(final String toCurrency) {
        return this.data.get(toCurrency);
    }
}
