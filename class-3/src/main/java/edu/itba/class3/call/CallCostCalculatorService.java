package edu.itba.class3.call;

import java.util.List;

import edu.itba.class3.call.exception.NoCallCalculatorFound;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
class CallCostCalculatorService {
	private final List<CallCostCalculator> callCostCalculatorServices;

	public double calculateCost(Call call) {
		return this.callCostCalculatorServices.stream()
				.filter(callCostCalculatorService -> callCostCalculatorService.appliesTo(call))
				.findFirst()
				.orElseThrow(() -> new NoCallCalculatorFound(call))
				.calculateCost(call);
	}
}
