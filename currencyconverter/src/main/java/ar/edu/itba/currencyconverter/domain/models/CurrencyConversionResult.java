package ar.edu.itba.currencyconverter.domain.models;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;

public record CurrencyConversionResult(
    CurrencyValue fromCurrencyValue,
    Map<CurrencyType, MoneyWithRate> toMoney,
    LocalDate date
) {

//    public CurrencyConversionResult(CurrencyValue fromCurrencyValue, Set<MoneyWithRate> toMoney) {
//        this.fromCurrencyValue = fromCurrencyValue;
//        this.toMoney = toMoney;
//        this.date = LocalDate.now();
//    }
}

