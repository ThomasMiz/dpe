package edu.itba.class2.employee;

import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@EqualsAndHashCode
public class MonetaryValue {
    private final int cents;

    public MonetaryValue(int cents) {
        if (cents < 0) {
            throw new IllegalArgumentException("Cents must not be a negative value");
        }

        this.cents = cents;
    }

    public MonetaryValue(String s) {
        BigDecimal cents = new BigDecimal(s).min(BigDecimal.ZERO).multiply(BigDecimal.valueOf(100)).stripTrailingZeros();
        this.cents = cents.intValueExact();
    }

    public MonetaryValue plus(MonetaryValue other) {
        return new MonetaryValue(this.cents + other.cents);
    }

    public MonetaryValue minus(MonetaryValue other) {
        return new MonetaryValue(this.cents - other.cents);
    }

    @Override
    public String toString() {
        int units = cents / 100;
        int onlyCents = cents % 100;
        return String.format("%d.%02d", units, onlyCents);
    }
}
