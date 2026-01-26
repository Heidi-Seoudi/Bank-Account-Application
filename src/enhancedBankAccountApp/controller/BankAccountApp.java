package enhancedBankAccountApp.controller;

import enhancedBankAccountApp.model.Account;
import enhancedBankAccountApp.view.BankAccountDataInput;

import java.util.Map;
import java.util.Scanner;


public class BankAccountApp {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Map<String, Account> accounts = BankAccountDataInput.readAndDisplayFile("NewBankAccounts.csv");
        String menu = """
                Pick an action from the following menu:
                1. Deposit
                2. Withdrawal
                3. Transfer
                4. Show account information
                0. Quit
                """;
        outer: while(true){
            System.out.println(menu);
            int choice  = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Must selece a valid number from the menu (1,2,3,4)");
                continue;
            }
            if (choice == 0) {
                break outer;
            }
            System.out.print("Provide your account number to log in: ");
            String accNum = scanner.nextLine();
            Account account = null;
            if(accounts.containsKey(accNum)) {
                account = accounts.get(accNum);
                System.out.println("Welcome "+account.getName());
            }
            else{
                System.out.println("This account number does not exist, please try again.");
                continue;
            }
            switch (choice){
                case 1:
                    System.out.print("Provide amount to deposit: ");
                    account.deposit(Double.parseDouble(scanner.nextLine()));
                    break;
                case 2:
                    System.out.print("Provide amount to withdraw: ");
                    account.withdraw(Double.parseDouble(scanner.nextLine()));
                    break;
                case 3:
                    System.out.print("Provide receiver account number: ");
                    String receiverAccNum = scanner.nextLine();
                    Account receiverAccount = null;
                    if(accounts.containsKey(receiverAccNum)) {
                        receiverAccount = accounts.get(receiverAccNum);
                    }
                    else{
                        System.out.println("This account number does not exist, please try again.");
                        continue;
                    }
                    System.out.print("Provide amount to transfer: ");
                    account.transfer(receiverAccount, Double.parseDouble(scanner.nextLine()));
                    break;
                case 4:
                    account.showInfo();
                    break;
                default:
                    System.out.println("Not a valid input!");
            }
        }
    }
}
