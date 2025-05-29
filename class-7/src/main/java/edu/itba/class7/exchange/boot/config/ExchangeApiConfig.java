package edu.itba.class7.exchange.boot.config;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ExchangeApiConfig {

  private List<ExchangeApiConfigItem> httpProviders;

  public ExchangeApiConfigItem defaultConfig() {
    return httpProviders.stream().findFirst().orElseThrow(MissingExchangeApiConfigException::new);
  }
}
