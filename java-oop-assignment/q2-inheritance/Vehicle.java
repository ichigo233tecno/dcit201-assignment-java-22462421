/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 2 - Inheritance
 */

public class Vehicle {
    private String plateNumber;
    private String driverName;
    private int capacity;
    private int currentPassengers;
    private double baseFare;

    public Vehicle(String plateNumber, String driverName, int capacity, double baseFare) {
        this.plateNumber = plateNumber;
        this.driverName = driverName;
        this.capacity = capacity;
        this.baseFare = baseFare;
        this.currentPassengers = 0;
    }

    public boolean boardPassengers(int count) {
        if (count <= 0) {
            System.out.println("Cannot board a non-positive number of passengers.");
            return false;
        }
        if (currentPassengers + count > capacity) {
            System.out.println(plateNumber + ": Not enough seats. Available: " + (capacity - currentPassengers));
            return false;
        }
        currentPassengers += count;
        System.out.println(plateNumber + ": Boarded " + count + " passenger(s). Total: " + currentPassengers + "/" + capacity);
        return true;
    }

    public boolean alightPassengers(int count) {
        if (count <= 0 || count > currentPassengers) {
            System.out.println(plateNumber + ": Invalid number of passengers alighting.");
            return false;
        }
        currentPassengers -= count;
        System.out.println(plateNumber + ": " + count + " passenger(s) alighted. Remaining: " + currentPassengers);
        return true;
    }

    public double calculateFare(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distance cannot be negative.");
        }
        return baseFare;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getDriverName() {
        return driverName;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrentPassengers() {
        return currentPassengers;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public String getInfo() {
        return String.format("%s | Plate: %s | Driver: %s | Seats: %d/%d | Base Fare: GHS %.2f",
                getClass().getSimpleName(), plateNumber, driverName, currentPassengers, capacity, baseFare);
    }

    public void displayInfo() {
        System.out.println(getInfo());
    }
}
