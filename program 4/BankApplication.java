import transaction.Account;
import reports.TransactionReport;

public class BankApplication {
    public static void main(String[] args) {
        Account account = new Account("ACC1001", 5000);
        account.deposit(1500);
        account.withdraw(1200);
        try {
            account.withdraw(10000);
        } catch (IllegalArgumentException error) {
            System.out.println("Rejected: " + error.getMessage());
        }
        TransactionReport.generate(account);
    }
}
