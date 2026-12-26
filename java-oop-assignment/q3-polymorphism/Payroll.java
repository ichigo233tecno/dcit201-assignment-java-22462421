/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 3 - Polymorphism
 */

import java.util.ArrayList;
import java.util.List;

public class Payroll {
    private List<Employee> employees;

    public Payroll() {
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        if (employee != null) {
            employees.add(employee);
        }
    }

    public double calculateTotalPayroll() {
        double total = 0.0;
        for (Employee e : employees) {
            total += e.calculatePay();
        }
        return total;
    }

    public Employee findHighestPaid() {
        if (employees.isEmpty()) {
            return null;
        }
        Employee highest = employees.get(0);
        for (Employee e : employees) {
            if (e.calculatePay() > highest.calculatePay()) {
                highest = e;
            }
        }
        return highest;
    }

    public void printPayrollReport() {
        System.out.println("--- Payroll Report ---");
        for (Employee e : employees) {
            System.out.println(e.getPayslip());
        }
        System.out.printf("Total Payroll: GHS %.2f%n", calculateTotalPayroll());
        Employee highest = findHighestPaid();
        if (highest != null) {
            System.out.printf("Highest Paid: %s (%s) - GHS %.2f%n",
                    highest.getName(), highest.getRole(), highest.calculatePay());
        }
    }
}
