package edu.itba.class2.money;

import java.math.BigDecimal;
import java.math.RoundingMode;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@EqualsAndHashCode
@Accessors(fluent = true)
public class Money {
	private final BigDecimal amount;

	protected Money(final BigDecimal amount) {
		this.amount = amount.setScale(2, RoundingMode.HALF_UP);
	}

	public Money by(final double value) {
		return new Money(this.amount.multiply(BigDecimal.valueOf(value)));
	}

	public Money times(final int times) {
		return new Money(this.amount.multiply(BigDecimal.valueOf(times)));
	}

}
