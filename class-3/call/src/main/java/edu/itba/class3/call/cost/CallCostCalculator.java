package edu.itba.class3.call.cost;

import edu.itba.class3.call.model.Call;

public interface CallCostCalculator {
	boolean appliesTo(Call call);

	double calculateCost(Call call);
}
