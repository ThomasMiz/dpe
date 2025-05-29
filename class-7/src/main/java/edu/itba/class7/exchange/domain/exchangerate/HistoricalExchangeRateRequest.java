package edu.itba.class7.exchange.domain.exchangerate;

import edu.itba.class7.exchange.domain.money.Currency;

import java.time.LocalDate;
import java.util.List;
import lombok.Builder;

@Builder
public record HistoricalExchangeRateRequest(
    LocalDate date, Currency baseCurrency, List<Currency> targetCurrencies) {}
