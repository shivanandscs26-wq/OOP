package reports;
import transaction.Account;

public class TransactionReport {
    public static void generate(Account account) {
        System.out.println("--- Transaction Report ---");
        System.out.println("Account: " + account.getNumber());
        System.out.print(account.getHistory());
        System.out.printf("Closing balance: Rs. %.2f%n", account.getBalance());
    }
}
