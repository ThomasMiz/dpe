package edu.itba.class7.exchange;

import edu.itba.class7.exchange.boot.Application;
import edu.itba.class7.exchange.domain.money.Currency;
import edu.itba.class7.exchange.domain.money.MoneyAmount;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.io.IOException;

import static edu.itba.class7.exchange.mock.JsonFileReader.readJsonFile;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;


/**
 * I NEED AN API First, think about how to create a proper IT with the current code.
 * Maybe use the historial scenario.
 * 
 * Eventually mode to use RestTemplate for external calls since we are using spring boot for a reason.
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = Application.class)
class CurrencyConverterAPITest {

  @Autowired
  private TestRestTemplate testRestTemplate;

  private MockWebServer mockWebServer;
  
  @BeforeEach
  public void setupApiTest() throws IOException {
    this.mockWebServer = new MockWebServer();
    this.mockWebServer.start(65432);  
  }
  

  @AfterEach
  void tearDown() throws IOException {
    this.mockWebServer.shutdown();
  }

  @Test
  void givenTheRequestFailsThenTheConversionShouldBeZero() {
    this.mockWebServer.enqueue(
        new MockResponse()
            .setResponseCode(200)
            .setHeader("Content-Type", "application/json")
            .setBody(readJsonFile("one_currency_response.json")));
    
    final var result = this.testRestTemplate.getForObject("/convert?amount=100&from=EUR&to=USD", MoneyAmount.class);
    assertThat(result, is(MoneyAmount.create(Currency.USD, 10200)));
  }
}
