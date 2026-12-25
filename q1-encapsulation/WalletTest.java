
// Name: Eliza Maame Yaa Dansoa Appiah
// Student ID: 22456519
// Question: 1 - Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Kofi Asare", "0559876543", "5678");

        // Test valid deposit
        System.out.println("Valid deposit: " + wallet1.deposit(4000));

        // Test invalid deposit
        System.out.println("Invalid deposit: " + wallet1.deposit(-200));

        // Test withdrawal with wrong PIN
        System.out.println("Wrong PIN: " + wallet1.withdraw(500, "9999"));

        // Test successful withdrawal
        System.out.println("Successful withdrawal: " + wallet1.withdraw(500, "1234"));

        // Test transfer
        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 1000, "1234"));

        // Test withdrawal larger than balance
        System.out.println("Insufficient balance: " + wallet1.withdraw(3000, "1234"));

        // Add extra money to test the daily limit independently
        System.out.println("Extra deposit: " + wallet1.deposit(4000));

        // Test withdrawal that breaks daily limit
        System.out.println("Daily limit exceeded: " + wallet1.withdraw(4000, "1234"));

        // Test transfer to null
        System.out.println("Transfer to null: "
                + wallet1.transfer(null, 100, "1234"));

        // Test transfer to same wallet
        System.out.println("Transfer to same wallet: "
                + wallet1.transfer(wallet1, 100, "1234"));

        // Test incorrect old PIN
        System.out.println("Wrong old PIN: "
                + wallet1.changePin("9999", "5678"));

        // Test invalid new PIN
        System.out.println("Invalid new PIN: "
                + wallet1.changePin("1234", "567"));

        // Test successful PIN change
        System.out.println("PIN changed: "
                + wallet1.changePin("1234", "4321"));

        // Test invalid phone number
        try {
            MoMoWallet wallet3 = new MoMoWallet(
                    "John Mensah", "12345", "1111");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        // Display both wallets
        System.out.println("\nFinal wallet details:");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}
