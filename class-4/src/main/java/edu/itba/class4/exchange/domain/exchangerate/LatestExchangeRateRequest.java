package edu.itba.class4.exchange.domain.exchangerate;

import edu.itba.class4.exchange.domain.money.Currency;
import lombok.Builder;

import java.util.List;

@Builder
public record LatestExchangeRateRequest(Currency baseCurrency, List<Currency> targetCurrencies) {}
