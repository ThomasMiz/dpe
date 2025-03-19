package edu.itba.class3.call.costcalculator;

import edu.itba.class3.call.Call;
import edu.itba.class3.call.CallCostCalculator;

public class NationalCallCostCalculator implements CallCostCalculator {

	@Override
	public boolean appliesTo(Call call) {
		return call.isNational();
	}

	@Override
	public double calculateCost(Call call) {
		return 0.5;
	}
}
