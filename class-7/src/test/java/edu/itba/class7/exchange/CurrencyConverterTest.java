package edu.itba.class7.exchange;

import static edu.itba.class7.exchange.domain.money.Currency.EUR;
import static edu.itba.class7.exchange.domain.money.Currency.JPY;
import static edu.itba.class7.exchange.domain.money.Currency.USD;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Map;

import edu.itba.class7.exchange.application.usecase.CurrencyConverter;
import edu.itba.class7.exchange.domain.exchangerate.ExchangeRateProvider;
import edu.itba.class7.exchange.domain.exchangerate.ExchangeRateResponse;
import edu.itba.class7.exchange.domain.money.MoneyAmount;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CurrencyConverterTest {

  @Mock
  private ExchangeRateProvider mockExchangeRateProvider;

  @Test
  void givenTheRequestFailsThenTheConversionShouldBeZero() {
    // Given
    when(this.mockExchangeRateProvider.getExchangeRate(any())).thenReturn(ExchangeRateResponse.empty());
    final var converter = new CurrencyConverter(this.mockExchangeRateProvider);

    // When
    final var result = converter.convert(MoneyAmount.create(EUR, 100), USD);

    // Then
    final var expected = MoneyAmount.create(USD, 0);
    assertThat(result, is(expected));
  }

  @Test
  void givenAValidConversionRateThenConversionShouldSucceed() {
    // Given
    when(this.mockExchangeRateProvider.getExchangeRate(any()))
        .thenReturn(new ExchangeRateResponse(Map.of(USD, 102.0)));
    final var converter = new CurrencyConverter(this.mockExchangeRateProvider);

    // When
    final var result = converter.convert(MoneyAmount.create(EUR, 100), USD);

    // Then
    final var expected = MoneyAmount.create(USD, 10200);
    assertThat(result, is(expected));
  }

  @Test
  void givenAValidConversionRateThenConversionShouldSucceedForTwoCurrencies() {
    // Given
    when(this.mockExchangeRateProvider.getExchangeRate(any()))
        .thenReturn(new ExchangeRateResponse(Map.of(USD, 102.0, JPY, 765.0)));
    final var converter = new CurrencyConverter(this.mockExchangeRateProvider);

    // When
    final var result = converter.convert(MoneyAmount.create(EUR, 100), List.of(USD, JPY));

    // Then
    final var expected = List.of(MoneyAmount.create(USD, 10200), MoneyAmount.create(JPY, 76500));
    assertThat(result, hasSize(2));
    assertThat(result, containsInAnyOrder(expected.toArray()));
  }

}