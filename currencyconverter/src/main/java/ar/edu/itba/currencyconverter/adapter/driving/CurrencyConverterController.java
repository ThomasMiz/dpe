package ar.edu.itba.currencyconverter.adapter.driving;

import ar.edu.itba.currencyconverter.api.ConvertApi;
import ar.edu.itba.currencyconverter.domain.ConvertCurrency200Response;
import ar.edu.itba.currencyconverter.domain.models.CurrencyConversionResult;
import ar.edu.itba.currencyconverter.domain.models.ExchangeCurrencyRequest;
import ar.edu.itba.currencyconverter.domain.models.HistoricalExchangeCurrencyRequest;
import ar.edu.itba.currencyconverter.domain.money.CurrencyType;
import ar.edu.itba.currencyconverter.domain.money.MonetaryValue;
import ar.edu.itba.currencyconverter.port.driving.CurrencyConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class CurrencyConverterController implements ConvertApi {
    private final CurrencyConverter currencyConverter;

    @Override
    public ResponseEntity<ConvertCurrency200Response> convertCurrency(String from, String to, BigDecimal amount, LocalDate date) {
        CurrencyType currencyFrom = new CurrencyType(from);
        Set<CurrencyType> currencyTo = Arrays.stream(to.split(",")).map(CurrencyType::new).collect(Collectors.toSet());
        MonetaryValue moneyAmount = new MonetaryValue(amount);

        CurrencyConversionResult conversionResult;
        if (date == null) {
            conversionResult = currencyConverter.convert(new ExchangeCurrencyRequest(currencyFrom, currencyTo, moneyAmount));
        } else {
            conversionResult = currencyConverter.convertHistorical(new HistoricalExchangeCurrencyRequest(currencyFrom, currencyTo, moneyAmount, date));
        }

        Map<String, BigDecimal> conversions = conversionResult.conversions().entrySet().stream().collect(Collectors.toMap(
                entry -> entry.getKey().toString(),
                entry -> entry.getValue().amount().amount()
        ));

        ConvertCurrency200Response response = new ConvertCurrency200Response()
                .amount(amount)
                .date(conversionResult.date())
                .conversions(conversions);

        return ResponseEntity.ok(response);
    }
}
