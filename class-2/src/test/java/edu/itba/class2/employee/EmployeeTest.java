package edu.itba.class2.employee;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

class EmployeeTest {

    @Test
    void givenAnEmployeeIShouldCalculateTheSalary() {
        // given
        final var employee = new Employee("John", "Doe", 1, new double[]{8, 8, 8, 8, 8}, 1, 1000, 2.3);

        // when
        final var salary = employee.calculateSalary();

        // then
        assertThat(salary, is(92000.0));
    }

    @ParameterizedTest(name = "{index} => {0}")
    @CsvSource({"'Normal case', John, Doe, 1, '8,8,8,8,8', 1, 1000, 2.3, 92000.0",
            "'Different level and basic pay', Jane, Smith, 2, '7,7,7,7,7', 2, 1200, 2.3, 193200.0",
            "'No hours worked', Alice, Johnson, 3, '0,0,0,0,0', 1, 1000, 2.3, 0.0",
            "'Level 0', Bob, Brown, 4, '8,8,8,8,8', 0, 1000, 2.3, 0.0",
            "'Basic pay 0', Charlie, Davis, 5, '8,8,8,8,8', 1, 0, 2.3, 0.0",
            "'Negative basic pay', Eve, White, 6, '8,8,8,8,8', 1, -1000, 2.3, 0.0",
            "'Negative level', Frank, Black, 7, '8,8,8,8,8', -1, 1000, 2.3, 0.0",
            "'More than 5 days', Grace, Green, 8, '8,8,8,8,8,8,8', 1, 1000, 2.3, 128800.0",
            "'Boss gets paid twice as much', Bob, DaBoss, 8, '8,8,8,8,8,8,8', 2, 1000, 2.3, 257600.0"})
    void givenAnEmployeeIShouldCalculateTheSalary(
            String scenario, String firstName, String lastName, int employeeId,
            String hoursPerDayStr, int level, double basicPay, double basicSalaryCoefficient,
            double expectedSalary

    ) {
        final String[] hoursStrArray = hoursPerDayStr.split(",");
        final double[] hoursPerDay = new double[hoursStrArray.length];
        for (int i = 0; i < hoursStrArray.length; i++) {
            hoursPerDay[i] = Double.parseDouble(hoursStrArray[i]);
        }

        // given
        final var employee = new Employee(firstName, lastName, employeeId, hoursPerDay, level, basicPay, basicSalaryCoefficient);

        // when
        final var salary = employee.calculateSalary();

        // then
        assertThat(salary, is(expectedSalary));
    }
}
