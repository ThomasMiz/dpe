package edu.itba.class2.money;

/**
 * WARNING! This example is PURELY academic, only intended to show we can do "if
 * removal". Again, `if` in validation code are generally OK. This is just a toy
 * example.
 */
public interface MoneyFactory {
	boolean applyFor(double amount);
	Money create(double amount);
}
