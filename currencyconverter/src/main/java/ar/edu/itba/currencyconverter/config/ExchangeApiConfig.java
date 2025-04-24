package ar.edu.itba.currencyconverter.config;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ExchangeApiConfig {
    private String url;
    private String apiKey;
}
