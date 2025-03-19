package edu.itba.class2.call;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter
public class Call {
    private final int fromCountryCode;
    private final int fromAreaCode;
    private final int fromPhoneNumber;

    private final int toCountryCode;
    private final int toAreaCode;
    private final int toPhoneNumber;

    public double calculateCost() {
        final List<CallCostFactory> callCostFactories = List.of(new LocalCallCostFactory(), new NationalCallCostFactory(), new InternationalCallCostFactory());

        return callCostFactories.stream()
                .filter(f -> f.appliesTo(this))
                .findFirst()
                .orElseThrow()
                .calculateCost(this);
    }
}
