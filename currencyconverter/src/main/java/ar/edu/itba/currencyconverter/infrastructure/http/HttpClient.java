package ar.edu.itba.currencyconverter.infrastructure.http;

public interface HttpClient {
    <T> HttpResponse<T> get(HttpRequest<T> request);
}
