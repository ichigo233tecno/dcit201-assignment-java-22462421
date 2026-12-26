/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 2 - Inheritance
 */

public class Taxi extends Vehicle {
    private boolean metered;
    private double ratePerKm;

    public Taxi(String plateNumber, String driverName, int capacity, double baseFare, boolean metered, double ratePerKm) {
        super(plateNumber, driverName, capacity, baseFare);
        this.metered = metered;
        this.ratePerKm = ratePerKm;
    }

    public boolean isMetered() {
        return metered;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    @Override
    public double calculateFare(double distanceKm) {
        if (!metered) {
            return super.calculateFare(distanceKm) + (distanceKm * ratePerKm * 0.9);
        }
        return super.calculateFare(distanceKm) + (distanceKm * ratePerKm);
    }

    @Override
    public String getInfo() {
        return super.getInfo() + String.format(" | Metered: %s | Rate: GHS %.2f/km", metered ? "Yes" : "No", ratePerKm);
    }
}
