package edu.itba.class2.employee;

public class Employee {
  public static final double BASIC_SALARY_COEFFICIENT = 2.30;

  private String firstName;
  private String lastName;
  private int employeeId;
  private double[] hoursPerDay;
  private int level;
  private double basicPay;

  public Employee(String firstName, String lastName, int employeeId, double[] hoursPerDay, int level,
      double basicPay) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.employeeId = employeeId;
    this.hoursPerDay = hoursPerDay;
    this.level = level;
    this.basicPay = basicPay;
  }

  public String getFirstName() {
    return this.firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return this.lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public int getEmployeeId() {
    return this.employeeId;
  }

  public void setEmployeeId(int employeeId) {
    this.employeeId = employeeId;
  }

  public double[] getHoursPerDay() {
    return this.hoursPerDay;
  }

  public void setHoursPerDay(double[] hoursPerDay) {
    this.hoursPerDay = hoursPerDay;
  }

  public int getLevel() {
    return this.level;
  }

  public void setLevel(int level) {
    this.level = level;
  }

  public double getBasicPay() {
    return this.basicPay;
  }

  public void setBasicPay(double basicPay) {
    this.basicPay = basicPay;
  }

  public double calculateSalary() {
    final double dailyPay = this.level * BASIC_SALARY_COEFFICIENT * this.basicPay;

    // total sum of normal hours in the month.
    int totalNormalHours = 0;
    for (int i = 0; i < this.hoursPerDay.length; i++) {
      totalNormalHours += this.hoursPerDay[i];
    }
    final double totalBasicSalary = dailyPay * totalNormalHours;
    return totalBasicSalary;
  }

}
