# Bank Application Using Packages

Create transaction.Account with deposit/withdrawal methods and a reports package for transaction reports. Import both into the main application.

## Source code

- [transaction/Account.java](transaction/Account.java)
- [reports/TransactionReport.java](reports/TransactionReport.java)
- [BankApplication.java](BankApplication.java)

Each Java file opens directly on GitHub. The PNG previews use the supplied jGRASP template with exact source text and output from a real Java 17 run. They are recreated previews, not captures of an actual jGRASP execution. Every source line is included across the numbered images.

## Code and output previews

![Bank Application Using Packages: code and output in the supplied jGRASP template](transaction-Account-jgrasp-01.png)

![Bank Application Using Packages: code and output in the supplied jGRASP template](transaction-Account-jgrasp-02.png)

![Bank Application Using Packages: code and output in the supplied jGRASP template](reports-TransactionReport-jgrasp-01.png)

![Bank Application Using Packages: code and output in the supplied jGRASP template](BankApplication-jgrasp-01.png)

## Run

From this exercise folder:

```text
javac -encoding UTF-8 -d out transaction/Account.java reports/TransactionReport.java BankApplication.java
java -cp out BankApplication
```

Compile each exercise independently because some exercises intentionally reuse class names such as `Student`.

### Verified output

```text
Rejected: Insufficient balance.
--- Transaction Report ---
Account: ACC1001
Opening: Rs. 5000.00 | Balance: Rs. 5000.00
Deposit: Rs. 1500.00 | Balance: Rs. 6500.00
Withdrawal: Rs. 1200.00 | Balance: Rs. 5300.00
Closing balance: Rs. 5300.00
```
