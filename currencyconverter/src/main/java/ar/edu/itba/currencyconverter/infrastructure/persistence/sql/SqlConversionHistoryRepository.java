package ar.edu.itba.currencyconverter.infrastructure.persistence.sql;

import ar.edu.itba.currencyconverter.domain.models.CurrencyConversionResult;
import ar.edu.itba.currencyconverter.domain.repository.ConversionHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class SqlConversionHistoryRepository implements ConversionHistoryRepository {
    private final ConversionEntityJpaRepository conversionEntityJpaRepository;
    private final ConversionHistoryMapper mapper;

    @Override
    public List<CurrencyConversionResult> getConversionHistory() {
        return conversionEntityJpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public void save(CurrencyConversionResult conversionResult) {
        conversionEntityJpaRepository.save(mapper.toEntity(conversionResult));
    }
}
