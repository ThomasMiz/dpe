package edu.itba.class2.call;

public abstract class CallCostFactory {

    public abstract boolean appliesTo(Call call);

    public abstract double  calculateCost(Call call);
}
