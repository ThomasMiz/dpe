package edu.itba.class2.employee;

import edu.itba.class2.employee.salary.EmployeeRole;
import edu.itba.class2.employee.salary.SalaryDetails;
import edu.itba.class2.employee.salary.money.SalaryMoney;
import edu.itba.class2.money.Money;
import lombok.Builder;

@Builder
public class Employee {
	private final int employeeId;
	private final int[] hoursPerDay;
	private final int level;
	private final double basicPay;
	private final String firstName;
	private final String lastName;
	private final EmployeeRole role;

	public Money calculateSalary() {
		final var basicPayMoney = SalaryMoney.from(this.basicPay);

		// This object is part of a refactoring related to topics we'll cover in future classes.
		final var salaryDetails = SalaryDetails.builder().basicPay(basicPayMoney).role(this.role)
				.hoursPerDay(this.hoursPerDay).level(this.level).build();

		return salaryDetails.calculateSalary();
	}

}
