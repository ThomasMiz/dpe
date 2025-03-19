package edu.itba.class2.employee;

import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@RequiredArgsConstructor
public class Employee {
    private final String firstName;
    private final String lastName;
    private final int employeeId;
    private final double[] hoursPerDay;
    private final int level;
    private final double basicPay;
    private final double getBasicSalaryCoefficient;

    public double calculateSalary() {
        final double dailyPay = this.level * this.getBasicSalaryCoefficient * this.basicPay;

        // total sum of normal hours in the month.
        double totalNormalHours = Arrays.stream(this.hoursPerDay).sum();
        final double totalBasicSalary = dailyPay * totalNormalHours;
        return Math.max(totalBasicSalary, 0);
    }
}
