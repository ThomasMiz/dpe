package edu.itba.class3.call.costcalculator;

import edu.itba.class3.call.Call;
import edu.itba.class3.call.CallCostCalculator;

public class InternationalCallCostCalculator implements CallCostCalculator {

	@Override
	public boolean appliesTo(Call call) {
		return call.isInternational();
	}

	@Override
	public double calculateCost(Call call) {
		return 1;
	}
}
