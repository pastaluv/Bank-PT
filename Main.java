import java.util.Scanner;

public class Main {
    public static void main(String[] arg) {
        Scanner scanner = new Scanner(System.in);
        int pinNo;
        int agn = 0;
        boolean isRunning = true;
        int balance = 0;

        System.out.println("--- Welcome to the Bank ---");

        do {
            System.out.print("Enter Pin No.: ");
            pinNo = scanner.nextInt();
            agn++;

            if (pinNo != 1234 && agn < 3) {
                System.out.println("Incorrect PIN. Please try again.");
            }
        } while (pinNo != 1234 && agn != 3);

        if (pinNo != 1234) {
            System.out.println("Account Locked. Too many incorrect attempts.");
            isRunning = false;
        }

        while (isRunning) {
            System.out.println("\nTransaction Menu");
            System.out.println("1. Balance Inquiry");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter 1-4: ");
            int menuAns = scanner.nextInt();

            switch (menuAns) {
                case 1:
                    seeBalance(balance);
                    break;

                case 2:
                    balance = deposit(balance, scanner);
                    break;

                case 3:
                    balance = withdraw(balance, scanner);
                    break;

                case 4:
                    System.out.println("Thank you for banking with us!");
                    isRunning = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose between 1 and 4.");
            }
        }

        scanner.close();
    }

    static void seeBalance(int balance) {
        System.out.println("Your balance is: Php " + balance);
    }

    static int deposit(int balance, Scanner scanner) {
        System.out.print("Enter deposit amount: ");
        int amount = scanner.nextInt();
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited Php " + amount);
        } else {
            System.out.println("Invalid amount!");
        }
        return balance;
    }

    static int withdraw(int balance, Scanner scanner) {
        System.out.print("Enter withdraw amount: ");
        int amount = scanner.nextInt();
        if (amount > balance) {
            System.out.println("Insufficient funds! Your current balance is only Php " + balance);
        } else if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else {
            balance -= amount;
            System.out.println("Successfully withdrew Php " + amount);
        }
        return balance;
    }
}
