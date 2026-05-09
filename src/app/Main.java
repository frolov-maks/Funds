package app;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        double balance = getBalance();

        double amount = getAmount(balance);

        validateAmount(balance, amount);
    }

    private static double getBalance() {
        return 1000.00;
    }

    private static double getAmount(double balance) {

        Scanner scanner = new Scanner(System.in);

        System.out.printf(
                "Balance is USD %.2f.%nEnter purchase amount, USD: ",
                balance
        );

        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid input! Enter a number.");
            System.exit(0);
        }

        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero!");
            System.exit(0);
        }

        return amount;
    }

    private static void validateAmount(double balance, double withdrawal) {

        if (withdrawal > balance) {

            System.out.println("Insufficient funds!");

        } else {

            balance = calculateBalance(balance, withdrawal);

            System.out.printf(
                    "Funds are OK. Purchase paid.%nBalance is USD %.2f",
                    balance
            );
        }
    }

    private static double calculateBalance(double balance, double withdrawal) {
        return balance - withdrawal;
    }
}