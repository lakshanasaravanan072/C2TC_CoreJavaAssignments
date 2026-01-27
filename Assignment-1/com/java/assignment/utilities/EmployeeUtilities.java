package com.java.assignment.utilities;

import com.java.assignment.employees.Employee;

public class EmployeeUtilities {
    public static void printEmployeeInfo(Employee employee) {
        employee.displayDetails();
    }

    public static void incrementSalary(Employee employee, double increment) {
        double newSalary = employee.getSalary() + increment;
        employee.setSalary(newSalary);
    }
}
