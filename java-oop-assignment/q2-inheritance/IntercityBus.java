/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 2 - Inheritance
 */

public class IntercityBus extends Vehicle {
    private String origin;
    private String destination;
    private double luggageAllowanceKg;

    public IntercityBus(String plateNumber, String driverName, int capacity, double baseFare,
                        String origin, String destination, double luggageAllowanceKg) {
        super(plateNumber, driverName, capacity, baseFare);
        this.origin = origin;
        this.destination = destination;
        this.luggageAllowanceKg = luggageAllowanceKg;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public double getLuggageAllowanceKg() {
        return luggageAllowanceKg;
    }

    @Override
    public double calculateFare(double distanceKm) {
        return super.calculateFare(distanceKm) + (distanceKm * 0.35);
    }

    @Override
    public String getInfo() {
        return super.getInfo() + String.format(" | %s -> %s | Luggage: %.1f kg", origin, destination, luggageAllowanceKg);
    }
}
