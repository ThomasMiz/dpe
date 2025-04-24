package ar.edu.itba.currencyconverter.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class AppConfig {

    @Bean
    @ConfigurationProperties("exchange.api")
    public ExchangeApiConfig exchangeApiConfig() {
        return new ExchangeApiConfig();
    }
}
