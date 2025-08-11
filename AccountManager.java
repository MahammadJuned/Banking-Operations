import java.util.List;
import java.util.ArrayList;
class AccountManager {
    private double balance;
    List<String> transactionHistory;
    public AccountManager(double initialBalance) {
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
    }
    
    public void deposit(double amount) {
        if(amount <= 0) {
            System.out.println("Amount shouble be positive");
            return;
        } 
        balance += amount;
        transactionHistory.add("-Deposited: " + amount + ", New Balance: " + balance);
        System.out.println(amount+" Deposited successfully.../n New Balance: " + balance);
    }

    public void withDraw(double amount) {
        if(amount <= 0) {
             System.out.println("Amount shouble be positive");
            return;
        } else if(amount > balance) {
            System.out.println("Insufficient funds");
            return;
        } else {
            balance -= amount;
            transactionHistory.add("-Withdrawn: " + amount+", New Balance: " + balance);
            System.out.println(amount+" Withdrawn successfully.../n New Balance: " + balance);
        }
    }

    public double getBalance() {
        return balance;
    }
}