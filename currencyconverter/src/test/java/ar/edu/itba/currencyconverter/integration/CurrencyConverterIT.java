package ar.edu.itba.currencyconverter.integration;

import ar.edu.itba.currencyconverter.port.driving.CurrencyConverter;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {CurrencyConverter.class})
public class CurrencyConverterIT {
}
