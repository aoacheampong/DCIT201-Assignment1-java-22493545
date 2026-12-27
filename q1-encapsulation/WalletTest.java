// Name: Andy Acheampong Opoku
// Student ID: 22493545
// Question 1: Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 =
                new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("Kojo Asare", "0559876543", "5678");

        System.out.println("Valid deposit: "
                + wallet1.deposit(4000));

        System.out.println("Invalid deposit: "
                + wallet1.deposit(0));

        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "0000"));

        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(500, "1234"));

        System.out.println("Transfer to Kojo: "
                + wallet1.transfer(wallet2, 1000, "1234"));

        System.out.println("Withdrawal above balance: "
                + wallet1.withdraw(10000, "1234"));

        System.out.println("Withdrawal above daily limit: "
                + wallet1.withdraw(4000, "1234"));

        System.out.println("PIN change: "
                + wallet1.changePin("1234", "4321"));

        System.out.println("Withdrawal with new PIN: "
                + wallet1.withdraw(100, "4321"));

        try {
                 new MoMoWallet("Invalid User", "12345", "1234");

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }

        System.out.println("\nFinal Wallet Details:");

        System.out.println(wallet1);

        System.out.println(wallet2);

        System.out.println("Ama Transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Kojo Transactions: "
                + wallet2.getTransactionCount());
    }
}