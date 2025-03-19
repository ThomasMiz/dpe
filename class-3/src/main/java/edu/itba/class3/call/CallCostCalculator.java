package edu.itba.class3.call;

public interface CallCostCalculator {
	boolean appliesTo(Call call);

	double calculateCost(Call call);
}
