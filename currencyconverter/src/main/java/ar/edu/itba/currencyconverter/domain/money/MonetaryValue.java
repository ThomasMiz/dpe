package ar.edu.itba.currencyconverter.domain.money;

import lombok.EqualsAndHashCode;
import lombok.Generated;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Getter
@EqualsAndHashCode
@Accessors(fluent = true)
public class MonetaryValue {
    public static final MonetaryValue ZERO = new MonetaryValue(BigDecimal.ZERO);

    private final BigDecimal amount;

    public MonetaryValue(final String amount) {
        this(new BigDecimal(amount));
    }

    public MonetaryValue(final BigDecimal amount) {
        this.amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public MonetaryValue(final double amount) {
        this(new BigDecimal(amount));
    }

    public MonetaryValue add(final MonetaryValue other) {
        return new MonetaryValue(amount.add(other.amount));
    }

    public MonetaryValue sub(final MonetaryValue other) {
        return new MonetaryValue(amount.subtract(other.amount));
    }

    public MonetaryValue multiply(final MonetaryValue other) {
        return new MonetaryValue(amount.multiply(other.amount));
    }

    public MonetaryValue multiply(final double value) {
        return new MonetaryValue(amount.multiply(BigDecimal.valueOf(value)));
    }

    @Override
    @Generated
    public String toString() {
        return amount.toPlainString();
    }
}
