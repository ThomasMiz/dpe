package edu.itba.class7.exchange.http;

import java.util.Map;

import lombok.Builder;

import static java.util.stream.Collectors.toMap;

@Builder
public record HttpRequest<T>(String endpoint, Map<String, Object> params, Map<String, String> headers,
		Class<T> responseType, T onError) {
	
	public Map<String, String> stringParams() {
		return params.entrySet().stream().collect(toMap(Map.Entry::getKey, e -> e.getValue().toString()));
	}
}
