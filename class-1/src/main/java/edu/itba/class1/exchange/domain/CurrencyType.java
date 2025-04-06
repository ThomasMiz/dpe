package edu.itba.class1.exchange.domain;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public class CurrencyType {
    private final String name;

    public CurrencyType(final String name) {
        this.name = name.substring(0, 3);
    }

    @Override
    public String toString() {
        return name;
    }
}
