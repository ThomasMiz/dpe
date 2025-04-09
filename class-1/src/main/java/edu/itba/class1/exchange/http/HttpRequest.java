package edu.itba.class1.exchange.http;

import lombok.Builder;

import java.util.Map;

@Builder
public record HttpRequest<T>(String endpoint, Map<String, Object> params, Map<String, String> headers,
                             Class<T> responseType, T onError) {
}
