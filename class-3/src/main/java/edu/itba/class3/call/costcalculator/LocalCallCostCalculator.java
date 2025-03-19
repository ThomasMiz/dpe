package edu.itba.class3.call.costcalculator;

import edu.itba.class3.call.Call;
import edu.itba.class3.call.CallCostCalculator;

public class LocalCallCostCalculator implements CallCostCalculator {

	@Override
	public boolean appliesTo(Call call) {
		return call.isLocal();
	}

	@Override
	public double calculateCost(Call call) {
		return 0.2;
	}
}
