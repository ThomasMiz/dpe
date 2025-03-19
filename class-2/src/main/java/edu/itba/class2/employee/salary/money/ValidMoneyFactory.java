package edu.itba.class2.employee.salary.money;

import edu.itba.class2.money.Money;
import edu.itba.class2.money.MoneyFactory;

public class ValidMoneyFactory implements MoneyFactory {

	@Override
	public boolean applyFor(double amount) {
		return amount > 0.0;
	}

	@Override
	public Money create(double amount) {
		return new SalaryMoney(amount);
	}
}
