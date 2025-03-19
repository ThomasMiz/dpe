package edu.itba.class2.money.exception;

import java.io.Serial;

public class NoMoneyFactoryFound extends RuntimeException {

	@Serial
	private static final long serialVersionUID = -7971917482642173193L;

	public NoMoneyFactoryFound(final String message) {
		super(message);
	}
}
