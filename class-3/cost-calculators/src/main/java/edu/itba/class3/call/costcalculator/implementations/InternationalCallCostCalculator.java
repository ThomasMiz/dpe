package edu.itba.class3.call.costcalculator.implementations;

import edu.itba.class3.call.model.Call;
import edu.itba.class3.call.cost.CallCostCalculator;

public class InternationalCallCostCalculator implements CallCostCalculator {

	@Override
	public boolean appliesTo(Call call) {
		return call.isInternational();
	}

	@Override
	public double calculateCost(Call call) {
		return 2;
	}
}
