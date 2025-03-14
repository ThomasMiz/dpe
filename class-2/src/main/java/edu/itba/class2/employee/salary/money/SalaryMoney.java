package edu.itba.class2.employee.salary.money;

import java.math.BigDecimal;
import java.util.List;

import edu.itba.class2.money.Money;
import edu.itba.class2.money.MoneyFactory;
import edu.itba.class2.money.exception.NoMoneyFactoryFound;

public class SalaryMoney extends Money {

  private static final List<MoneyFactory> moneyFactories =
      List.of(new ValidMoneyFactory(), new NoOpMoneyFactory());

  SalaryMoney(double amount) {
    super(BigDecimal.valueOf(amount));
  }

  @Override
  public Money by(double value) {
    return from(super.by(value));
  }

  @Override
  public Money times(int times) {
    return from(super.times(times));
  }

  private static Money from(Money money) {
    return from(money.amount().doubleValue());
  }

  public static Money from(double amount) {
    return moneyFactories.stream()
        .filter(moneyFactory -> moneyFactory.applyFor(amount))
        .findFirst()
        .orElseThrow(() -> new NoMoneyFactoryFound("Amount: " + amount))
        .create(amount);

  }
}
