package ar.edu.itba.currencyconverter.config;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
public class ExchangeApiConfig {
    private String apiKey;
}
