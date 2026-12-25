public class WalletTest {

public static void main(String[] args) {
      MoMoWallet wallet1 = new MoMoWallet("Emmanuella Bonsu", "0241234567", "1234");
    MoMoWallet wallet2 = new MoMoWallet("kojo Owusu", "0559876543", "5678");

    System.out.println("Valid Deposit: " + wallet1.deposit(4000));

    System.out.println("Invalid Deposit: " + wallet1.deposit(-500));

    System.out.println("Wrong PIN Withdrawal: " + wallet1.withdraw(500, "9999"));

    System.out.println("Successful Withdrawal: " + wallet1.withdraw(1000, "1234"));

    System.out.println("Successful Transfer: " + wallet1.transfer(wallet2, 1500, "1234"));

    System.out.println("Withdrawal Above Balance: " + wallet1.withdraw(5000, "1234"));

    System.out.println("Daily Limit Withdrawal: " + wallet1.withdraw(3000, "1234"));

    System.out.println("PIN Change: " + wallet1.changePin("1234", "4321"));

    try {
        MoMoWallet wallet3 = new MoMoWallet("Peter Mensah", "1234567890", "1111");
    } catch (IllegalArgumentException e) {
        System.out.println("Invalid Phone Number Caught: " + e.getMessage());
    }
    
    System.out.println("\nFinal Wallet Details:");

    System.out.println(wallet1);
    System.out.println(wallet2);

}
}