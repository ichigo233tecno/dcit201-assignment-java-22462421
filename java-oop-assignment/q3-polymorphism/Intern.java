/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 3 - Polymorphism
 */

public class Intern extends Employee {
    private double stipend;
    private String university;

    public Intern(String name, String employeeId, String department, double stipend, String university) {
        super(name, employeeId, department);
        this.stipend = stipend;
        this.university = university;
    }

    public double getStipend() {
        return stipend;
    }

    public String getUniversity() {
        return university;
    }

    @Override
    public double calculatePay() {
        return stipend;
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
