package edu.itba.class2.call;

public class LocalCallCostFactory extends NationalCallCostFactory {

    @Override
    public boolean appliesTo(Call call) {
        return super.appliesTo(call) && call.getFromAreaCode() == call.getToAreaCode();
    }

    @Override
    public double calculateCost(Call call) {
        return 0.2;
    }
}
