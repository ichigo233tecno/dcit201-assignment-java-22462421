/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 3 - Polymorphism
 */

public class PayrollTest {
    public static void main(String[] args) {
        System.out.println("=== Q3: Payroll Polymorphism Test ===");

        Payroll payroll = new Payroll();
        payroll.addEmployee(new HourlyEmployee("Akosua Frimpong", "EMP-101", "Operations", 45.0, 46));
        payroll.addEmployee(new CommissionEmployee("Esi Agyemang", "EMP-102", "Sales", 1800.0, 25000.0, 0.08));
        payroll.addEmployee(new Intern("Daniel Tetteh", "EMP-103", "IT", 900.0, "University of Ghana"));
        payroll.addEmployee(new HourlyEmployee("Samuel Osei", "EMP-104", "Logistics", 40.0, 38));

        payroll.printPayrollReport();
    }
}
