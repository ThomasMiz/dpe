package edu.itba.class7.exchange.boot.config;

import lombok.Builder;

@Builder
public record ExchangeApiConfigItem(String apiKey, String name, String baseUrl) {

}
