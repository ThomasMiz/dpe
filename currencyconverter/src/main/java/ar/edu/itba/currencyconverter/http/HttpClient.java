package ar.edu.itba.currencyconverter.http;

public interface HttpClient {
    <T> HttpResponse<T> get(HttpRequest<T> request);
}
