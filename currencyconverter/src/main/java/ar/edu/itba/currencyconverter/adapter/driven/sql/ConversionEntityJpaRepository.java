package ar.edu.itba.currencyconverter.adapter.driven.sql;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConversionEntityJpaRepository extends JpaRepository<ConversionEntity, Long> {
}
