/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 2 - Inheritance
 */

public class VipBus extends IntercityBus {
    private boolean hasAirConditioning;
    private boolean hasWifi;
    private double luxurySurcharge;

    public VipBus(String plateNumber, String driverName, int capacity, double baseFare,
                  String origin, String destination, double luggageAllowanceKg,
                  boolean hasAirConditioning, boolean hasWifi, double luxurySurcharge) {
        super(plateNumber, driverName, capacity, baseFare, origin, destination, luggageAllowanceKg);
        this.hasAirConditioning = hasAirConditioning;
        this.hasWifi = hasWifi;
        this.luxurySurcharge = luxurySurcharge;
    }

    public boolean hasAirConditioning() {
        return hasAirConditioning;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    public double getLuxurySurcharge() {
        return luxurySurcharge;
    }

    @Override
    public double calculateFare(double distanceKm) {
        return super.calculateFare(distanceKm) + luxurySurcharge;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + String.format(" | AC: %s | WiFi: %s | VIP Surcharge: GHS %.2f",
                hasAirConditioning ? "Yes" : "No", hasWifi ? "Yes" : "No", luxurySurcharge);
    }
}
