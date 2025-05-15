package ar.edu.itba.currencyconverter.application;

import ar.edu.itba.currencyconverter.domain.models.ExchangeCurrencyRequest;
import ar.edu.itba.currencyconverter.domain.models.HistoricalExchangeCurrencyRequest;
import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.money.MonetaryValue;
import ar.edu.itba.currencyconverter.port.driving.CurrencyConverter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.time.LocalDate;
import java.util.Set;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "ar.edu.itba.currencyconverter.infrastructure.persistence")
@EntityScan(basePackages = "ar.edu.itba.currencyconverter.infrastructure.persistence")
@ComponentScan(basePackages = "ar.edu.itba.currencyconverter")
public class Application {
    public static void main(String[] args) {
        final var context = SpringApplication.run(Application.class, args);

        final CurrencyType usd = new CurrencyType("USD");
        final CurrencyType eur = new CurrencyType("EUR");
        final CurrencyType jpy = new CurrencyType("JPY");

        final CurrencyConverter currencyConverter = context.getBean(CurrencyConverter.class);

        final var convertedAmount = currencyConverter.convert(new ExchangeCurrencyRequest(usd, Set.of(eur, jpy), new MonetaryValue("100")));
        System.out.println("Converted amount: " + convertedAmount);

        final var historicalRate = currencyConverter.convertHistorical(new HistoricalExchangeCurrencyRequest(usd, Set.of(eur, jpy), new MonetaryValue("100"), LocalDate.of(2000, 1, 1)));
        System.out.println("Converted amount for 2024-01-01: " + historicalRate);
    }
}
