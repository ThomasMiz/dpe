package edu.itba.class2.employee.salary;

import java.util.Arrays;

import edu.itba.class2.money.Money;
import lombok.Builder;

@Builder
public class SalaryDetails {
	private static final Double BASIC_SALARY_COEFFICIENT = 2.30;

	private EmployeeRole role;
	private final Money basicPay;
	private final int level;
	private final int[] hoursPerDay;

	public Money calculateSalary() {
		final var totalNormalHours = this.getTotalNormalHours();
		return this.getDailyPay().times(totalNormalHours);
	}

	private Money getDailyPay() {
		return this.basicPay.by(this.level).by(this.role.getCoefficient()).by(BASIC_SALARY_COEFFICIENT);
	}

	private int getTotalNormalHours() {
		return Arrays.stream(this.hoursPerDay).sum();
	}
}
