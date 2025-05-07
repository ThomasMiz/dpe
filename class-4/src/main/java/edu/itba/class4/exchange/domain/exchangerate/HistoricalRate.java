package edu.itba.class4.exchange.domain.exchangerate;

import java.time.LocalDate;

import lombok.Builder;

@Builder
public record HistoricalRate(LocalDate date, ExchangeRateResponse exchangeRateResponse) {

  public static HistoricalRate empty() {
    return new HistoricalRate(LocalDate.now(), ExchangeRateResponse.empty());
  }
}
