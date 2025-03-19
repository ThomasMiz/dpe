package edu.itba.class2.call;

public class NationalCallCostFactory extends CallCostFactory {

    @Override
    public boolean appliesTo(Call call) {
        return call.getFromCountryCode() == call.getToCountryCode();
    }

    @Override
    public double calculateCost(Call call) {
        return 0.5;
    }
}
