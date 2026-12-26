/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 2 - Inheritance
 */

public class VehicleTest {
    public static void main(String[] args) {
        System.out.println("=== Q2: Vehicle Inheritance Test ===");

        Trotro trotro = new Trotro("GT-4512-22", "Kojo Asante", 15, 6.0, "Madina - Circle", true);
        Taxi taxi = new Taxi("GW-8831-21", "Yaw Owusu", 4, 15.0, true, 4.5);
        IntercityBus bus = new IntercityBus("AS-2209-23", "Kofi Manu", 45, 70.0, "Accra", "Kumasi", 20.0);
        VipBus vip = new VipBus("AS-9001-24", "Abena Darko", 35, 95.0, "Accra", "Kumasi", 30.0, true, true, 40.0);

        trotro.boardPassengers(12);
        trotro.alightPassengers(3);
        taxi.boardPassengers(2);
        bus.boardPassengers(40);
        vip.boardPassengers(30);

        Vehicle[] fleet = { trotro, taxi, bus, vip };
        System.out.println("\nFleet Details & Sample Fares:");
        for (Vehicle v : fleet) {
            v.displayInfo();
            double sampleDistance = (v instanceof IntercityBus) ? 250.0 : 12.0;
            System.out.printf("  Fare for %.1f km: GHS %.2f%n", sampleDistance, v.calculateFare(sampleDistance));
        }

        System.out.println("\nInheritance checks:");
        System.out.println("  vip instanceof IntercityBus: " + (vip instanceof IntercityBus));
        System.out.println("  vip instanceof Vehicle: " + (vip instanceof Vehicle));
    }
}
