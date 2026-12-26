/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 3 - Polymorphism
 */

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String employeeId, String department, double hourlyRate, double hoursWorked) {
        super(name, employeeId, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 40) {
            return hourlyRate * hoursWorked;
        }
        double overtimeHours = hoursWorked - 40;
        return (40 * hourlyRate) + (overtimeHours * hourlyRate * 1.5);
    }

    @Override
    public String getRole() {
        return "Hourly Employee";
    }
}
