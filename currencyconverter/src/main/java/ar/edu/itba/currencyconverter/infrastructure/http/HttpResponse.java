package ar.edu.itba.currencyconverter.infrastructure.http;

import lombok.Builder;
import org.apache.http.HttpStatus;

@Builder
public record HttpResponse<T>(T data, int statusCode, String statusMessage) {
    public static <T> HttpResponse<T> error(final T data, final String message) {
        return new HttpResponse<>(data, HttpStatus.SC_INTERNAL_SERVER_ERROR, message);
    }
}
