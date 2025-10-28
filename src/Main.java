import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        Account account = new Account("ACC123", 1234, 1000.0);

        while (true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. View Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter PIN: ");
                    int pin1 = sc.nextInt();

                    if (account.verifyPin(pin1)) {
                        System.out.print("Enter deposit amount: ");
                        double depAmount = sc.nextDouble();
                        account.deposit(depAmount);
                    } else {
                        System.out.println(" Invalid PIN! Deposit cancelled.");
                    }
                    break;

                case 2:
                    System.out.print("Enter PIN: ");
                    int pin2 = sc.nextInt();

                    if (account.verifyPin(pin2)) {
                        System.out.print("Enter withdraw amount: ");
                        double withAmount = sc.nextDouble();
                        account.withdraw(withAmount);
                    } else {
                        System.out.println(" Invalid PIN! Withdrawal cancelled.");
                    }
                    break;

                case 3:
                    System.out.println("Current Balance: " + account.getAccountBalance());
                    break;

                case 4:
                    System.out.println("\n--- Transaction History ---");
                    for (String trans : account.getTransactionHistory()) {
                        System.out.println(trans);
                    }
                    break;

                case 5:
                    System.out.println(" Thank you for using the Bank System.");
                    sc.close();
                    return;

                default:
                    System.out.println(" Invalid choice! Try again.");
            }
        }
    }
}
