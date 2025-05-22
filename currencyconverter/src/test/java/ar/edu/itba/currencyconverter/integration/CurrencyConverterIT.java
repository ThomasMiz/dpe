package ar.edu.itba.currencyconverter.integration;

import ar.edu.itba.currencyconverter.IntegrationTest;
import ar.edu.itba.currencyconverter.adapter.driven.FreeCurrencyExchangeApiService;
import ar.edu.itba.currencyconverter.domain.models.CurrencyConversionResult;
import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.models.ExchangeCurrencyRequest;
import ar.edu.itba.currencyconverter.domain.money.MonetaryValue;
import ar.edu.itba.currencyconverter.domain.usecase.CurrencyConverterImpl;
import ar.edu.itba.currencyconverter.infrastructure.http.UniRestHttpClient;
import ar.edu.itba.currencyconverter.port.driving.CurrencyConverter;
import okhttp3.mockwebserver.MockResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Set;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {CurrencyConverterImpl.class, FreeCurrencyExchangeApiService.class, UniRestHttpClient.class})
public class CurrencyConverterIT extends IntegrationTest {

    @Autowired
    private CurrencyConverter currencyConverter;

    @Test
    void testy() {
        this.mockWebServer.enqueue(
                new MockResponse()
                        .setResponseCode(200)
                        .setHeader("Content-Type", "application/json")
                        .setBody("{\"data\":{\"USD\":1.1331828146}}")
        );

        final CurrencyType eur = new CurrencyType("EUR");
        final CurrencyType usd = new CurrencyType("USD");
        CurrencyConversionResult result = currencyConverter.convert(new ExchangeCurrencyRequest(eur, Set.of(usd), new MonetaryValue("100")));
        assertThat(result.conversions().get(usd).amount(), is(new MonetaryValue("113.32")));
    }
}
