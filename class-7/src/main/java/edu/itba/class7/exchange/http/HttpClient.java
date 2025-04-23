package edu.itba.class7.exchange.http;

public interface HttpClient {
	<T> HttpResponse<T> get(HttpRequest<T> request);
}
