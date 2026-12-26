/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 2 - Inheritance
 */

public class Trotro extends Vehicle {
    private String route;
    private boolean hasMate;

    public Trotro(String plateNumber, String driverName, int capacity, double baseFare, String route, boolean hasMate) {
        super(plateNumber, driverName, capacity, baseFare);
        this.route = route;
        this.hasMate = hasMate;
    }

    public String getRoute() {
        return route;
    }

    public boolean hasMate() {
        return hasMate;
    }

    @Override
    public double calculateFare(double distanceKm) {
        // Trotro charges base fare plus GHS 0.50 per km beyond 5 km
        double extraKm = Math.max(0, distanceKm - 5.0);
        return super.calculateFare(distanceKm) + (extraKm * 0.50);
    }

    @Override
    public String getInfo() {
        return super.getInfo() + String.format(" | Route: %s | Mate: %s", route, hasMate ? "Yes" : "No");
    }
}
