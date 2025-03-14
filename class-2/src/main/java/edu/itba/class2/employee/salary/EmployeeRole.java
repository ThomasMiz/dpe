package edu.itba.class2.employee.salary;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum EmployeeRole {
	MANAGER(2), REGULAR(1), DIRECTOR(3);
	private final int coefficient;

}
