package ar.edu.itba.currencyconverter.domain;

import ar.edu.itba.currencyconverter.domain.models.*;
import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.money.MonetaryValue;
import ar.edu.itba.currencyconverter.domain.usecase.CurrencyConverterImpl;
import ar.edu.itba.currencyconverter.port.driven.ConversionHistoryRepository;
import ar.edu.itba.currencyconverter.port.driven.CurrencyExchangeServicePort;
import ar.edu.itba.currencyconverter.port.driving.CurrencyConverter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CurrencyConverterImplTest {

    @Mock
    private CurrencyExchangeServicePort currencyExchangeService;
    @Mock
    private ConversionHistoryRepository conversionHistoryRepository;

    private final CurrencyType usd = new CurrencyType("USD");
    private final CurrencyType eur = new CurrencyType("EUR");
    private final CurrencyType jpy = new CurrencyType("JPY");

    @Test
    void givenTheRequestFailsThenTheConversionShouldBeZero() {
        // Given
        when(currencyExchangeService.convert(eur, Set.of(usd))).thenReturn(Map.of(usd, new ExchangeRate(eur, usd, 0)));
        final CurrencyConverter converter = new CurrencyConverterImpl(currencyExchangeService, conversionHistoryRepository);

        // When
        final CurrencyConversionResult result = converter.convert(new ExchangeCurrencyRequest(eur, Set.of(usd), new MonetaryValue("100")));

        // Then
        assertThat(result.conversions().get(usd).amount(), is(MonetaryValue.ZERO));
    }

    @Test
    void givenAValidConversionRateThenConversionShouldSucceed() {
        // Given
        when(currencyExchangeService.convert(eur, Set.of(usd))).thenReturn(Map.of(usd, new ExchangeRate(eur, usd, 1.02)));
        //when(conversionHistoryRepository.save());

        final CurrencyConverter converter = new CurrencyConverterImpl(currencyExchangeService, conversionHistoryRepository);

        // When
        final CurrencyConversionResult result = converter.convert(new ExchangeCurrencyRequest(eur, Set.of(usd), new MonetaryValue("100")));

        // Then
        assertThat(result.conversions().get(usd).amount(), is(new MonetaryValue("102.00")));
    }

    @Test
    void givenManyValidConversionRatesThenConversionShouldSucceed() {
        // Given
        when(currencyExchangeService.convert(eur, Set.of(usd, jpy))).thenReturn(Map.of(
                usd, new ExchangeRate(eur, usd, 1.03),
                jpy, new ExchangeRate(jpy, usd, 420)
        ));

        final var converter = new CurrencyConverterImpl(currencyExchangeService, conversionHistoryRepository);

        // When
        final CurrencyConversionResult result = converter.convert(new ExchangeCurrencyRequest(eur, Set.of(usd, jpy), new MonetaryValue("100")));

        // Then
        assertThat(result.conversions().get(usd).amount(), is(new MonetaryValue("103")));
        assertThat(result.conversions().get(jpy).amount(), is(new MonetaryValue("42000")));
        assertThat(result.conversions().size(), is(2));
    }

    @Test
    void givenAValidHistoricalRateThenConversionShouldSucceed() {
        // Given
        LocalDate date = LocalDate.of(2025, 4, 6);
        when(currencyExchangeService.historicalRate(eur, Set.of(usd), date)).thenReturn(Map.of(
                usd, new DatedExchangeRate(new ExchangeRate(eur, usd, 1.02), date)
        ));

        final CurrencyConverter converter = new CurrencyConverterImpl(currencyExchangeService, conversionHistoryRepository);

        // When
        final CurrencyConversionResult result = converter.convertHistorical(new HistoricalExchangeCurrencyRequest(eur, Set.of(usd), new MonetaryValue("100"), date));

        // Then
        assertThat(result.conversions().get(usd).amount(), is(new MonetaryValue("102.00")));
    }

    @Test
    void givenManyValidHistoricalRatesThenConversionShouldSucceed() {
        // Given
        LocalDate date = LocalDate.of(2025, 4, 6);
        when(currencyExchangeService.historicalRate(eur, Set.of(usd, jpy), date)).thenReturn(Map.of(
                usd, new DatedExchangeRate(new ExchangeRate(eur, usd, 1.03), date),
                jpy, new DatedExchangeRate(new ExchangeRate(jpy, usd, 420), date)
        ));

        final var converter = new CurrencyConverterImpl(currencyExchangeService, conversionHistoryRepository);

        // When
        final CurrencyConversionResult result = converter.convertHistorical(new HistoricalExchangeCurrencyRequest(eur, Set.of(usd, jpy), new MonetaryValue("100"), date));

        // Then
        assertThat(result.conversions().get(usd).amount(), is(new MonetaryValue("103")));
        assertThat(result.conversions().get(jpy).amount(), is(new MonetaryValue("42000")));
        assertThat(result.conversions().size(), is(2));
    }

    @Test
    void givenManyValidConversionRatesThenRatedConversionShouldSucceed() {
        // Given
        when(currencyExchangeService.convert(eur, Set.of(usd, jpy))).thenReturn(Map.of(
                usd, new ExchangeRate(eur, usd, 1.03),
                jpy, new ExchangeRate(jpy, usd, 420)
        ));

        final var converter = new CurrencyConverterImpl(currencyExchangeService, conversionHistoryRepository);

        // When
        final CurrencyConversionResult result = converter.convert(new ExchangeCurrencyRequest(eur, Set.of(usd, jpy), new MonetaryValue("100")));

        // Then
        assertThat(result.conversions().get(usd).amount(), is(new MonetaryValue("103")));
        assertThat(result.conversions().get(jpy).amount(), is(new MonetaryValue("42000")));
        assertThat(result.conversions().size(), is(2));
    }

    @Test
    void testAdd() {
        MonetaryValue a = new MonetaryValue("10.00");
        MonetaryValue b = new MonetaryValue("5.55");
        MonetaryValue result = a.add(b);

        assertThat(result, is(new MonetaryValue("15.55")));
    }

    @Test
    void testSub() {
        MonetaryValue a = new MonetaryValue("10.00");
        MonetaryValue b = new MonetaryValue("3.45");
        MonetaryValue result = a.sub(b);

        assertThat(result, is(new MonetaryValue("6.55")));
    }

    @Test
    void testMultiplyByMonetaryValue() {
        MonetaryValue a = new MonetaryValue("2.00");
        MonetaryValue b = new MonetaryValue("3.00");
        MonetaryValue result = a.multiply(b);

        assertThat(result, is(new MonetaryValue("6.00")));
    }

    @Test
    void testMultiplyByDouble() {
        MonetaryValue a = new MonetaryValue("2.50");
        MonetaryValue result = a.multiply(4.0);

        assertThat(result, is(new MonetaryValue("10.00")));
    }
}
