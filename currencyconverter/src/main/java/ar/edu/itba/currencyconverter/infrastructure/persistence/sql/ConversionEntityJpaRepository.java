package ar.edu.itba.currencyconverter.infrastructure.persistence.sql;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConversionEntityJpaRepository extends JpaRepository<ConversionEntity, Long> {
}
