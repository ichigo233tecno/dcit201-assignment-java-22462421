/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 3 - Polymorphism
 */

public class CommissionEmployee extends Employee {
    private double baseSalary;
    private double totalSales;
    private double commissionRate;

    public CommissionEmployee(String name, String employeeId, String department,
                              double baseSalary, double totalSales, double commissionRate) {
        super(name, employeeId, department);
        this.baseSalary = baseSalary;
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    @Override
    public double calculatePay() {
        return baseSalary + (totalSales * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission Employee";
    }
}
