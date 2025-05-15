package ar.edu.itba.currencyconverter.infrastructure.persistence.sql;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class ConversionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromCurrency;

    // comma-separated lists xd
    private String toCurrencies;
    private String rates;
    private String convertedValues;

    private double amount;

    @Temporal(TemporalType.DATE)
    private LocalDate date;
}
