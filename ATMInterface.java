import java.util.Scanner;

// Bank Account Class
class BankAccount {
    private double balance;

    // Constructor
    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
            System.out.println("Amount deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Amount withdrawn: ₹" + amount);
        }
    }

    // Check balance
    public void checkBalance() {
        System.out.println("Current balance: ₹" + balance);
    }
}


// ATM Class
class ATM {
    private BankAccount account;
    private Scanner scanner;

    // Constructor
    public ATM(BankAccount account) {
        this.account = account;
        scanner = new Scanner(System.in);
    }

    // Display ATM menu
    public void showMenu() {
        int choice;

        do {
            System.out.println("\n========== ATM MACHINE ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.println("=================================");
            System.out.print("Enter your choice: ");

            // Validate menu input
            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.next();
                System.out.print("Enter your choice: ");
            }

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    account.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ₹");

                    while (!scanner.hasNextDouble()) {
                        System.out.println("Please enter a valid amount.");
                        scanner.next();
                        System.out.print("Enter amount to deposit: ₹");
                    }

                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ₹");

                    while (!scanner.hasNextDouble()) {
                        System.out.println("Please enter a valid amount.");
                        scanner.next();
                        System.out.print("Enter amount to withdraw: ₹");
                    }

                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-4.");
            }

        } while (choice != 4);

        scanner.close();
    }
}


// Main Class
public class ATMInterface {

    public static void main(String[] args) {

        // Create bank account with initial balance
        BankAccount account = new BankAccount(10000);

        // Connect ATM with bank account
        ATM atm = new ATM(account);

        // Start ATM
        atm.showMenu();
    }
}