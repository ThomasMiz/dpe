package ar.edu.itba.currencyconverter.infrastructure.http;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

@Component
@ConditionalOnProperty(
        value = "http.client.implementation",
        havingValue = "RestTemplate",
        matchIfMissing = true
)
public class RestTemplateHttpClient implements HttpClient {
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public <T> HttpResponse<T> get(HttpRequest<T> request) {
        try {
            MultiValueMap<String, String> queryParamsMap = new LinkedMultiValueMap<>();
            for (Map.Entry<String, Object> entry : request.params().entrySet()) {
                if (entry.getValue() != null) {
                    queryParamsMap.add(entry.getKey(), entry.getValue().toString());
                }
            }

            String uri = UriComponentsBuilder.fromUriString(request.endpoint())
                    .queryParams(queryParamsMap)
                    .toUriString();

            HttpHeaders headers = new HttpHeaders();
            headers.setAll(request.headers());

            HttpEntity<Void> entity = new HttpEntity<>(headers);

            ResponseEntity<T> response = restTemplate.exchange(
                    uri,
                    HttpMethod.GET,
                    entity,
                    request.responseType()
            );

            return new HttpResponse<>(response.getBody(), response.getStatusCode().value(), null);
        } catch (Exception e) {
            return HttpResponse.error(request.onError(), e.getMessage());
        }
    }
}
