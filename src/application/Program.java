package application;

import model.entities.Account;
import model.exceptions.DomainException;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner enter = new Scanner(System.in);

                System.out.println("Enter account data");
                System.out.print("Number: ");
                int accountNumber = enter.nextInt();
                System.out.print("Holder: ");
                enter.nextLine();
                String accountHolder = enter.nextLine();
                System.out.print("Initial balance: ");
                double balance = enter.nextDouble();
                System.out.print("Withdraw limit: ");
                double withdrawLimit = enter.nextDouble();

                Account account = new Account(balance, accountHolder, accountNumber, withdrawLimit);

                System.out.println();
                System.out.print("Enter amount for withdraw: ");
                double withdraw = enter.nextDouble();

            try {
                account.withdraw(withdraw);
                System.out.println(account);
            }
            catch (DomainException e) {
                System.out.println(e.getMessage());
            }

        enter.close();
    }
}
