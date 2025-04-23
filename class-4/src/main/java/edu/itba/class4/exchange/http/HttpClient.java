package edu.itba.class4.exchange.http;

public interface HttpClient {
	<T> HttpResponse<T> get(HttpRequest<T> request);
}
