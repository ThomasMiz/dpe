package edu.itba.class7.exchange.application.exchangerate;

import edu.itba.class7.exchange.http.HttpClient;
import edu.itba.class7.exchange.http.HttpRequest;
import edu.itba.class7.exchange.http.HttpResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Component
@ConditionalOnProperty(name = "http.client", havingValue = "resttemplate")
public class RestTemplateHttpClient implements HttpClient {

  private final RestTemplate restTemplate;

  public RestTemplateHttpClient(final RestTemplateBuilder restTemplateBuilder) {
    log.info("Using RestTemplate as HTTP client");
    this.restTemplate = restTemplateBuilder.build();
  }

  @Override
  public <T> HttpResponse<T> get(final HttpRequest<T> request) {
    final var headers = new HttpHeaders(MultiValueMap.fromSingleValue(request.headers()));
    final var requestEntity = new HttpEntity<>(headers);
    final var url = UriComponentsBuilder.fromUriString(request.endpoint())
        .queryParams(MultiValueMap.fromSingleValue(request.stringParams()))
        .encode()
        .toUriString();

    try {
      final var responseEntity = restTemplate.exchange(url, HttpMethod.GET, requestEntity, request.responseType());
      if (responseEntity.getStatusCode().isError()) {
        return HttpResponse.error(request.onError(), responseEntity.getStatusCode().toString());
      }
      return HttpResponse.<T>builder().data(responseEntity.getBody())
          .statusMessage(responseEntity.getStatusCode().toString()).build();
    } catch (final RestClientResponseException e) {
      return HttpResponse.error(request.onError(), e.getMessage());
    }
  }
}
