package ar.edu.itba.currencyconverter;

import ar.edu.itba.currencyconverter.config.ExchangeApiConfig;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.io.IOException;

import static org.mockito.Mockito.when;

public class IntegrationTest {

    protected MockWebServer mockWebServer;

    @MockitoBean
    protected ExchangeApiConfig apiConfig;

    @BeforeEach
    void setUp() throws IOException {
        this.mockWebServer = new MockWebServer();
        this.mockWebServer.start();

        when(apiConfig.getUrl()).thenReturn(String.format("http://localhost:%d", mockWebServer.getPort()));
        when(apiConfig.getApiKey()).thenReturn("super-mega-api-key");
    }

    @AfterEach
    void tearDown() throws IOException {
        this.mockWebServer.shutdown();
    }
}
