public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        // 1. Valid and invalid deposits
        System.out.println("Valid deposit (6000): " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));
        System.out.println("Invalid deposit (0): " + ama.deposit(0.0));

        // 2. Withdrawal with wrong PIN
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(200.0, "9999"));

        // 3. Successful withdrawal
        System.out.println("Withdraw 1000 (valid): " + ama.withdraw(1000.0, "1234"));

        // 4. Transfer between wallets
        System.out.println("Transfer 1500 Ama -> Kwame: " + ama.transfer(kwame, 1500.0, "1234"));

        // 5. Withdrawal larger than balance
        System.out.println("Kwame withdraw 5000 (> balance): " + kwame.withdraw(5000.0, "4321"));

        // 6. Withdrawal that breaks the daily limit (Ama already withdrew 1000 + transferred 1500 = 2500 today)
        System.out.println("Ama withdraw 3000 (breaks daily limit): " + ama.withdraw(3000.0, "1234"));

        // 7. PIN change
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "2468"));
        System.out.println("Withdraw 100 with new PIN: " + ama.withdraw(100.0, "2468"));

        // 8. Invalid phone number caught
        try {
            new MoMoWallet("Kojo Mensah", "1234567890", "1111");
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught invalid phone number: " + ex.getMessage());
        }

        // Final wallet states
        System.out.println("\n--- Final Wallets ---");
        System.out.println(ama + " | txns: " + ama.getTransactionCount());
        System.out.println(kwame + " | txns: " + kwame.getTransactionCount());
    }
}