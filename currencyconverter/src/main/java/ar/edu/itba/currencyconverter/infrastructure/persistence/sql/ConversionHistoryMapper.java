package ar.edu.itba.currencyconverter.infrastructure.persistence.sql;

import ar.edu.itba.currencyconverter.domain.models.CurrencyConversionResult;
import ar.edu.itba.currencyconverter.domain.models.MoneyWithRate;
import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.money.CurrencyValue;
import ar.edu.itba.currencyconverter.domain.money.MonetaryValue;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
class ConversionHistoryMapper {

    public CurrencyConversionResult toDomain(ConversionEntity entity) {
        CurrencyType fromCurrency = new CurrencyType(entity.getFromCurrency());
        MonetaryValue amount = new MonetaryValue(entity.getAmount());
        LocalDate date = entity.getDate();

        CurrencyValue from = new CurrencyValue(amount, fromCurrency);

        String[] toCurrencies = entity.getToCurrencies().split(",");
        String[] rates = entity.getRates().split(",");
        String[] convertedValues = entity.getConvertedValues().split(",");

        Map<CurrencyType, MoneyWithRate> conversions = HashMap.newHashMap(toCurrencies.length);

        for (int i = 0; i < toCurrencies.length; i++) {
            CurrencyType toCurrency = new CurrencyType(toCurrencies[i]);
            double rate = Double.parseDouble(rates[i]);
            MonetaryValue convertedValue = new MonetaryValue(convertedValues[i]);
            conversions.put(toCurrency, new MoneyWithRate(convertedValue, rate));
        }

        return new CurrencyConversionResult(from, conversions, date);
    }

    public ConversionEntity toEntity(CurrencyConversionResult conversionResult) {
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

        return entity;
    }
}
