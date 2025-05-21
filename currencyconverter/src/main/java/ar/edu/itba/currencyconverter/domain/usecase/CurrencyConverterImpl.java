package ar.edu.itba.currencyconverter.domain.usecase;

import ar.edu.itba.currencyconverter.domain.models.*;
import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.money.CurrencyValue;
import ar.edu.itba.currencyconverter.domain.money.MonetaryValue;
import ar.edu.itba.currencyconverter.port.driven.ConversionHistoryRepository;
import ar.edu.itba.currencyconverter.port.driven.CurrencyExchangeServicePort;
import ar.edu.itba.currencyconverter.port.driving.CurrencyConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Map;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
public class CurrencyConverterImpl implements CurrencyConverter {
    private final CurrencyExchangeServicePort currencyExchangeService;
    private final ConversionHistoryRepository conversionHistoryRepository;

    @Override
    public CurrencyConversionResult convert(ExchangeCurrencyRequest request) {
        Map<CurrencyType, ExchangeRate> exchangeRates = currencyExchangeService.convert(request.fromCurrency(), request.toCurrencies());

        MonetaryValue amount = request.amount();
        final var toCurrenciesResult = request.toCurrencies().stream().collect(Collectors.toMap(
                c -> c,
                c -> new MoneyWithRate(amount.multiply(exchangeRates.get(c).rate()), exchangeRates.get(c).rate()))
        );

        final var fromCurrencyValue = new CurrencyValue(amount, request.fromCurrency());

        final var conversionResult = new CurrencyConversionResult(fromCurrencyValue, toCurrenciesResult, LocalDate.now());

        conversionHistoryRepository.save(conversionResult);

        return conversionResult;
    }

    @Override
    public CurrencyConversionResult convertHistorical(HistoricalExchangeCurrencyRequest request) {
        Map<CurrencyType, DatedExchangeRate> exchangeRates = currencyExchangeService.historicalRate(
                request.currencyRequest().fromCurrency(),
                request.currencyRequest().toCurrencies(),
                request.date()
        );

        MonetaryValue amount = request.currencyRequest().amount();
        final var toCurrenciesResult = request.currencyRequest().toCurrencies().stream().collect(Collectors.toMap(
                c -> c,
                c -> new MoneyWithRate(amount.multiply(exchangeRates.get(c).exchangeRate().rate()), exchangeRates.get(c).exchangeRate().rate()))
        );

        final var fromCurrencyValue = new CurrencyValue(amount, request.currencyRequest().fromCurrency());

        final var conversionResult = new CurrencyConversionResult(fromCurrencyValue, toCurrenciesResult, request.date());

        conversionHistoryRepository.save(conversionResult);

        return conversionResult;
    }
}
