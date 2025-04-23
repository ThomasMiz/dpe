package ar.edu.itba.currencyconverter.adapter;

import com.google.gson.Gson;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import ar.edu.itba.currencyconverter.http.HttpClient;
import ar.edu.itba.currencyconverter.http.HttpRequest;
import ar.edu.itba.currencyconverter.http.HttpResponse;
import org.springframework.stereotype.Component;

@Component
public class UniRestHttpClient implements HttpClient {
    @Override
    public <T> HttpResponse<T> get(final HttpRequest<T> request) {
        try {
            final var jsonResponse = Unirest.get(request.endpoint()).queryString(request.params())
                    .headers(request.headers()).asJson();
            if (jsonResponse.getStatus() != 200) {
                return HttpResponse.error(request.onError(), jsonResponse.getStatusText());
            }
            final var typedResponse = new Gson().fromJson(jsonResponse.getBody().toString(), request.responseType());
            return HttpResponse.<T>builder().data(typedResponse).statusCode(jsonResponse.getStatus())
                    .statusMessage(jsonResponse.getStatusText()).build();
        } catch (final UnirestException e) {
            return HttpResponse.error(request.onError(), e.getMessage());
        }
    }
}
