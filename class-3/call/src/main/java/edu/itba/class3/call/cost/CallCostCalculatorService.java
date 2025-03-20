package edu.itba.class3.call.cost;

import java.util.List;

import edu.itba.class3.call.exception.CallCostCalculatorNotFound;
import edu.itba.class3.call.model.Call;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CallCostCalculatorService {
	private final List<CallCostCalculator> callCostCalculatorServices;

	public double calculateCost(Call call) {
		return this.callCostCalculatorServices.stream()
				.filter(callCostCalculatorService -> callCostCalculatorService.appliesTo(call))
				.findFirst()
				.orElseThrow(() -> new CallCostCalculatorNotFound(call))
				.calculateCost(call);
	}
}
