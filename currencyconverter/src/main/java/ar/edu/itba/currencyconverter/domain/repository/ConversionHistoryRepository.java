package ar.edu.itba.currencyconverter.domain.repository;

import ar.edu.itba.currencyconverter.domain.models.ConversionHistory;

public interface ConversionHistoryRepository {

    ConversionHistory getConversionHistory();
}
