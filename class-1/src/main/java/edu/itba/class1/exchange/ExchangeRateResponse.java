package edu.itba.class1.exchange;

import lombok.AllArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Setter
@AllArgsConstructor
class ExchangeRateResponse {
    private Map<String, Double> data;

    public static ExchangeRateResponse empty() {
        return new ExchangeRateResponse(Map.of()) {
            @Override
            public double getExchange(String toCurrency) {
                return 0;
            }
        };
    }

    public double getExchange(final String toCurrency) {
        return this.data.get(toCurrency);
    }
}
