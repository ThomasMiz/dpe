package ar.edu.itba.currencyconverter.integration;


import ar.edu.itba.currencyconverter.adapter.driven.FreeCurrencyExchangeApiService;
import ar.edu.itba.currencyconverter.adapter.driven.sql.ConversionEntity;
import ar.edu.itba.currencyconverter.adapter.driven.sql.ConversionEntityJpaRepository;
import ar.edu.itba.currencyconverter.adapter.driven.sql.SqlConversionHistoryRepository;
import ar.edu.itba.currencyconverter.application.Application;
import ar.edu.itba.currencyconverter.domain.models.CurrencyConversionResult;
import ar.edu.itba.currencyconverter.domain.models.ExchangeCurrencyRequest;
import ar.edu.itba.currencyconverter.domain.models.MoneyWithRate;
import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.money.CurrencyValue;
import ar.edu.itba.currencyconverter.domain.money.MonetaryValue;
import ar.edu.itba.currencyconverter.domain.usecase.CurrencyConverterImpl;
import ar.edu.itba.currencyconverter.infrastructure.http.UniRestHttpClient;
import ar.edu.itba.currencyconverter.port.driven.ConversionHistoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ContextConfiguration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.springframework.test.util.AssertionErrors.assertEquals;

@DataJpaTest
@ContextConfiguration(classes = {Application.class})
public class RepositoryTest {
    @Autowired
    private SqlConversionHistoryRepository conversionHistoryRepository;

    @Autowired
    private ConversionEntityJpaRepository jpaRepository;


    @BeforeEach
    void clearDatabase() {
        jpaRepository.deleteAll();
    }


    @Test
    void testSaveConversion() {
        // Given
        final CurrencyType eur = new CurrencyType("EUR");

        CurrencyConversionResult conversionResult = new CurrencyConversionResult(
                new CurrencyValue(new MonetaryValue("100"), eur),
                Map.of(eur, new MoneyWithRate(new MonetaryValue("113.32"), 1.1331828146)),
                LocalDate.now()
        );

        ConversionEntity entity = new ConversionEntity();

        entity.setFromCurrency(conversionResult.from().currency().getName());

        List<String> toCurrencies = new ArrayList<>();
        List<String> rates = new ArrayList<>();
        List<String> convertedValues = new ArrayList<>();

        conversionResult.conversions().forEach((key, value) -> {
            toCurrencies.add(key.getName());
            rates.add(Double.toString(value.rate()));
            convertedValues.add(value.amount().toString());
        });

        entity.setToCurrencies(String.join(",", toCurrencies));
        entity.setRates(String.join(",", rates));
        entity.setConvertedValues(String.join(",", convertedValues));

        entity.setAmount(conversionResult.from().value().amount().doubleValue());
        entity.setDate(conversionResult.date());

        jpaRepository.save(entity);

        assertEquals("",1, conversionHistoryRepository.getConversionHistory().size());
    }
}
