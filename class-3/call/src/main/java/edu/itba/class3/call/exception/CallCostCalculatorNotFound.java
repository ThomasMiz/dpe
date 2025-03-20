package edu.itba.class3.call.exception;

import java.io.Serial;

import edu.itba.class3.call.model.Call;

public class CallCostCalculatorNotFound extends RuntimeException {

	@Serial
	private static final long serialVersionUID = 6094165459338732667L;

	public CallCostCalculatorNotFound(final Call call) {
		super(call.toString());
	}
}
