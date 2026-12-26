/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 1 - Encapsulation
 */

public class WalletTest {
    public static void main(String[] args) {
        System.out.println("=== Q1: MoMoWallet Encapsulation Test ===");

        MoMoWallet kwame = new MoMoWallet("Kwame Mensah", "0241234567", "1234", 1000.0, 800.0);
        MoMoWallet ama = new MoMoWallet("Ama Boateng", "0559876543", "4321", 250.0, 1000.0);

        System.out.println("Initial state:");
        System.out.println("  " + kwame);
        System.out.println("  " + ama);

        // 1. Valid and invalid deposits
        kwame.deposit(200.0);
        kwame.deposit(-50.0);

        // 2. Valid withdrawal
        kwame.withdraw(150.0, "1234");

        // 3. Transfer between wallets
        kwame.sendMoney(ama, 300.0, "1234");

        // 4. Daily limit check (spent 450 so far; limit is 800)
        kwame.withdraw(400.0, "1234");

        // 5. PIN change
        kwame.changePin("1234", "5678");
        kwame.withdraw(50.0, "5678");

        // 6. Lockout test on Ama's wallet after 3 wrong PINs
        System.out.println("\nTesting PIN lockout on Ama's wallet:");
        ama.withdraw(10.0, "0000");
        ama.withdraw(10.0, "1111");
        ama.withdraw(10.0, "2222");
        ama.withdraw(10.0, "4321"); // should stay locked

        System.out.println("\nFinal state:");
        System.out.println("  " + kwame);
        System.out.println("  " + ama);
    }
}
