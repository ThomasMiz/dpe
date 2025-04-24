package ar.edu.itba.currencyconverter;

import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;

public class IntegrationTest {

    protected MockWebServer mockWebServer;

    @BeforeEach
    void setUp() throws IOException {
        this.mockWebServer = new MockWebServer();
        this.mockWebServer.start();

    }
}
