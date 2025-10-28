import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Account {
    private String accountNo;
    private int accountPin;
    private double accountBalance;
    private Date transactionDate;
    private List<String> transactionHistory = new ArrayList<>();

    public Account(String accountNo, int accountPin, double initialBalance) {
        this.accountNo = accountNo;
        this.accountPin = accountPin;
        this.accountBalance = initialBalance;
        this.transactionDate = new Date();
        transactionHistory.add("Account created with Balance: " + initialBalance + " on " + transactionDate);
    }

    public boolean verifyPin(int pin) {
        return this.accountPin == pin;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            accountBalance += amount;
            transactionDate = new Date();
            transactionHistory.add("Deposited: " + amount + " on " + transactionDate);
            System.out.println(" Amount deposited successfully!");
        } else {
            System.out.println(" Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
            transactionDate = new Date();
            transactionHistory.add("Withdrawn: " + amount + " on " + transactionDate);
            System.out.println(" Withdrawal successful!");
        } else {
            System.out.println(" Insufficient balance or invalid amount.");
        }
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public List<String> getTransactionHistory() {
        return transactionHistory;
    }

    @Override
    public String toString() {
        return "Account{" +
                "Account No='" + accountNo + '\'' +
                ", Balance=" + accountBalance +
                ", Last Transaction Date=" + transactionDate +
                '}';
    }
}
