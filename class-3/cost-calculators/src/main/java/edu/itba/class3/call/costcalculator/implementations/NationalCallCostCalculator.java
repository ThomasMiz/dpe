package edu.itba.class3.call.costcalculator.implementations;

import edu.itba.class3.call.model.Call;
import edu.itba.class3.call.cost.CallCostCalculator;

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
