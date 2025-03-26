package edu.itba.class2.employee;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import java.math.BigDecimal;
import java.math.RoundingMode;

import edu.itba.class2.employee.salary.EmployeeRole;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class EmployeeTest {

	@Test
	void givenARegularEmployeeIShouldCalculateTheSalary() {
		// given
		final var employee = Employee.builder()
				.firstName("John")
				.lastName("Doe")
				.employeeId(1)
				.hoursPerDay(new int[]{8, 8, 8, 8, 8})
				.role(EmployeeRole.REGULAR)
				.level(1)
				.basicPay(1000)
				.build();

		// when
		final var salary = employee.calculateSalary();

		// then
		assertThat(salary.amount(), is(getMoneyAmount(92000)));
	}

	@Test
	void givenAManagerEmployeeIShouldCalculateTheSalary() {
		// given
		final var employee = Employee.builder()
				.firstName("John")
				.lastName("Doe")
				.employeeId(2)
				.hoursPerDay(new int[]{8, 8, 8, 8, 8})
				.role(EmployeeRole.MANAGER)
				.level(1)
				.basicPay(1000)
				.build();

		// when
		final var salary = employee.calculateSalary();

		// then
		assertThat(salary.amount(), is(getMoneyAmount(184000)));
	}

	private static BigDecimal getMoneyAmount(double amount) {
		return BigDecimal.valueOf(amount).setScale(2,
				RoundingMode.HALF_UP);
	}

	@ParameterizedTest(name = "{index} => {0}")
	@CsvSource({"'Normal case', John, Doe, 1, '8,8,8,8,8', 1, 1000, 92000.0",
			"'Different level and basic pay', Jane, Smith, 2, '7,7,7,7,7', 2, 1200, 193200.0",
			"'No hours worked', Alice, Johnson, 3, '0,0,0,0,0', 1, 1000, 0.0",
			"'Level 0', Bob, Brown, 4, '8,8,8,8,8', 0, 1000, 0.0",
			"'Basic pay 0', Charlie, Davis, 5, '8,8,8,8,8', 1, 0, 0.0",
			"'Negative basic pay', Eve, White, 6, '8,8,8,8,8', 1, -1000, 0.0",
			"'Negative level', Frank, Black, 7, '8,8,8,8,8', -1, 1000, 0.0",
			"'More than 5 days', Grace, Green, 8, '8,8,8,8,8,8,8', 1, 1000, 128800.0"})
	void givenAnEmployeeIShouldCalculateTheSalary(String scenario, String firstName, String lastName, int employeeId,
			String hoursPerDayStr, int level, double basicPay, double expectedSalary) {
		final var hoursStrArray = hoursPerDayStr.split(",");
		final var hoursPerDay = new int[hoursStrArray.length];
		for (int i = 0; i < hoursStrArray.length; i++) {
			hoursPerDay[i] = Integer.parseInt(hoursStrArray[i]);
		}

		// given
		final var employee = Employee.builder()
				.firstName(firstName)
				.lastName(lastName)
				.employeeId(employeeId)
				.hoursPerDay(hoursPerDay)
				.level(level)
				.basicPay(basicPay)
				.role(EmployeeRole.REGULAR)
				.build();

		// when
		final var salary = employee.calculateSalary();

		// then
		assertThat(salary.amount(), is(getMoneyAmount(expectedSalary)));
	}

}
