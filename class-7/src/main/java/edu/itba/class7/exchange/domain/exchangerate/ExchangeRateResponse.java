package edu.itba.class7.exchange.domain.exchangerate;

import java.util.Map;

import edu.itba.class7.exchange.domain.money.Currency;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExchangeRateResponse {

  private Map<Currency, Double> data;

  public static ExchangeRateResponse empty() {
    return new ExchangeRateResponse(Map.of()) {
      @Override
      public double getExchange(Currency toCurrency) {
        return 0;
      }
    };
  }

  public double getExchange(final Currency toCurrency) {
    return this.data.getOrDefault(toCurrency, 0.0);
  }
}
