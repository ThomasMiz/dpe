package edu.itba.class4.exchange.domain.exchangerate;

public interface ExchangeRateProvider {

  ExchangeRateResponse getExchangeRate(LatestExchangeRateRequest request);

  HistoricalExchangeRateResponse getHistoricalExchangeRate(HistoricalExchangeRateRequest request);
}
