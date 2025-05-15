package ar.edu.itba.currencyconverter.application;

import ar.edu.itba.currencyconverter.domain.models.CurrencyType;
import ar.edu.itba.currencyconverter.domain.models.ExchangeCurrencyRequest;
import ar.edu.itba.currencyconverter.domain.models.MonetaryValue;
import ar.edu.itba.currencyconverter.port.driving.CurrencyConverter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.time.LocalDate;
import java.util.Set;

@SpringBootApplication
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

        final var historicalRate = currencyConverter.convertHistorical(usd, Set.of(eur, jpy),
                LocalDate.of(2000, 1, 1), new MonetaryValue("100"));
        System.out.println("Converted amount for 2024-01-01: " + historicalRate);
    }
}
