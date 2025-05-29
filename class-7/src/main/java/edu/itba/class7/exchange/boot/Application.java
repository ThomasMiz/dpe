package edu.itba.class7.exchange.boot;

import static edu.itba.class7.exchange.domain.money.Currency.EUR;
import static edu.itba.class7.exchange.domain.money.Currency.USD;

import edu.itba.class7.exchange.application.usecase.CurrencyConverter;
import edu.itba.class7.exchange.domain.exchangerate.ExchangeRateProvider;
import edu.itba.class7.exchange.domain.money.MoneyAmount;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "edu.itba.class7.exchange")
public class Application {

  public static void main(String[] args) {
    final var context = SpringApplication.run(Application.class, args);
    final var exchangeRateProvider = context.getBean(ExchangeRateProvider.class);
    final var currencyConverter = new CurrencyConverter(exchangeRateProvider);
    final var convertedAmount = currencyConverter.convert(MoneyAmount.create(EUR, 100), USD);
    System.out.println("Converted amount: " + convertedAmount);
  }
}
