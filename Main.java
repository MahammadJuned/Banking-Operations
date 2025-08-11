import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Banking App");
        System.out.println("Enter Initial amount to deposit: ");
        double initialAmount = sc.nextDouble();
        AccountManager accountManager = new AccountManager(initialAmount);
        while(true) {
            System.out.println("PRESS 1 TO DEPOSIT MONEY");
            System.out.println("PRESS 2 TO WITHDRAW MONEY");
            System.out.println("PRESS 3 TO VIEW THE BALANCE");
            System.out.println("PRESS 4 TO VIEW TRANSACTION HISTORY");
            System.out.println("PRESS 0 TO EXIT THE SYSTEM");
            int option = sc.nextInt();
            switch(option) {
                case 1: System.out.println("Enter amount to deposit: ");
                        double depositMoney = sc.nextDouble();
                        accountManager.deposit(depositMoney);
                        System.out.println("--------------------------------");
                        break;
                 case 2: System.out.println("Enter amount to withdraw: ");
                        double withdrawMoney = sc.nextDouble();
                        accountManager.withDraw(withdrawMoney);
                        System.out.println("--------------------------------");
                        break;
                case 3: System.out.println(accountManager.getBalance());
                        System.out.println("--------------------------------");
                        break;
                case 4: System.out.println("Transaction History: ");
                        for(String transactions: accountManager.transactionHistory) {
                            System.out.println(transactions);
                        }
                        System.out.println("--------------------------------");
                        break;
                case 0: System.out.println("Exiting the System...");
                        System.exit(0);
                default: System.out.println("Enter a valid option");
                
            }
          
        }
    }
}
