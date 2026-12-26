/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 3 - Polymorphism
 */

public abstract class Employee {
    private String name;
    private String employeeId;
    private String department;

    public Employee(String name, String employeeId, String department) {
        this.name = name;
        this.employeeId = employeeId;
        this.department = department;
    }

    public abstract double calculatePay();

    public abstract String getRole();

    public String getName() {
        return name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public String getPayslip() {
        return String.format("[%s] %s (%s) - Dept: %s | Pay: GHS %.2f",
                employeeId, name, getRole(), department, calculatePay());
    }
}
