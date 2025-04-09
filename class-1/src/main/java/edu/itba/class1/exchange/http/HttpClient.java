package edu.itba.class1.exchange.http;

public interface HttpClient {
    <T> HttpResponse<T> get(HttpRequest<T> request);
}
