package edu.itba.class7.exchange.application.usecase;

import edu.itba.class7.exchange.domain.exchangerate.ExchangeRateProvider;
import edu.itba.class7.exchange.domain.exchangerate.LatestExchangeRateRequest;
import edu.itba.class7.exchange.domain.money.Currency;
import edu.itba.class7.exchange.domain.money.MoneyAmount;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CurrencyConverter {
  private final ExchangeRateProvider exchangeRateProvider;

  public MoneyAmount convert(final MoneyAmount moneyAmount, final Currency toCurrency) {
    return this.convert(moneyAmount, List.of(toCurrency)).getFirst();
  }

  public List<MoneyAmount> convert(
      final MoneyAmount moneyAmount, final List<Currency> targetCurrencies) {
    if (targetCurrencies.isEmpty()) {
      return Collections.emptyList();
    }

    final var exchangeRates =
        this.exchangeRateProvider.getExchangeRate(
            LatestExchangeRateRequest.builder()
                .baseCurrency(moneyAmount.currency())
                .targetCurrencies(targetCurrencies)
                .build());
    return targetCurrencies.stream()
        .map(
            toCurrency ->
                this.makeConversion(
                    exchangeRates.getExchange(toCurrency), moneyAmount.amount(), toCurrency))
        .toList();
  }

  private MoneyAmount makeConversion(
      final double exchangeRate, final BigDecimal amount, final Currency toCurrency) {
    final var convertedAmount = amount.multiply(BigDecimal.valueOf(exchangeRate));
    return MoneyAmount.create(toCurrency, convertedAmount);
  }
}
