package edu.itba.class2.call;

public class InternationalCallCostFactory extends CallCostFactory {

    @Override
    public boolean appliesTo(Call call) {
        return true;
    }

    @Override
    public double calculateCost(Call call) {
        return 1.0;
    }
}
