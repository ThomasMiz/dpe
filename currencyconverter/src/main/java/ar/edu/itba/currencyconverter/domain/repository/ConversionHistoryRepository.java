package ar.edu.itba.currencyconverter.domain.repository;

import ar.edu.itba.currencyconverter.domain.models.CurrencyConversionResult;

import java.util.List;

public interface ConversionHistoryRepository {

    List<CurrencyConversionResult> getConversionHistory();

    void save(CurrencyConversionResult conversionResult);
}
