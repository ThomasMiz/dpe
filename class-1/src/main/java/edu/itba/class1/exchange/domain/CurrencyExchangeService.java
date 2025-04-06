package edu.itba.class1.exchange.domain;

import java.util.Map;
import java.util.Set;

public interface CurrencyExchangeService {

    Map<CurrencyType, ExchangeRate> convert(final CurrencyType fromCurrency, final Set<CurrencyType> toCurrencies);
}
