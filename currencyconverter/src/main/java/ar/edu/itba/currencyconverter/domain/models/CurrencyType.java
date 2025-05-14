package ar.edu.itba.currencyconverter.domain.models;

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
