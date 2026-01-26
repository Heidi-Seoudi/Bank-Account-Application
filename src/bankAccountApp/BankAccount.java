package bankAccountApp;

import java.util.Random;

public class BankAccount {

    private String name;
    private String SSN;
    private String accountType;
    private String accountNumber;
    private double balance;
    private static int UNIQUE_NUM = 10000;
    private static Random random = new Random();

    public BankAccount(String name, String SSN, String accountType, double initialDeposit) {
        this.name = name;
        this.SSN = SSN;
        this.accountType = accountType;
        this.balance = initialDeposit;
        generateAccountNumber();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void generateAccountNumber() {

        String accountNumber =
                (accountType.equals("Savings")?1:2)+SSN.substring(SSN.length()-2)
                + UNIQUE_NUM + random.nextInt(100,1000);
        UNIQUE_NUM++;
        this.accountNumber = accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount >= 0) {
            balance += amount;
            System.out.println("Successful Deposit!");
            System.out.printf("Current Account Balance: $%.2f%n", balance);
        }
    }

    public boolean withdraw(double amount){
        if(amount>balance){
            System.out.println("Insufficient Funds!");
            System.out.printf("Current Account Balance: $%.2f%n",balance);
            return false;
        }
        balance-=amount;
        System.out.println("Successful Withdraw!");
        System.out.printf("Current Account Balance: $%.2f%n",balance);
        return true;
    }

    public boolean transfer(BankAccount receiver, double amount){
        if(withdraw(amount)){
            receiver.deposit(amount);
            return true;
        }
        return false;
    }

    public void showInfo(){
        String info = """
                Account Number: %s
                Full Name: %s
                Account Type: %s
                Account Balance: $%.2f
                """.formatted(accountNumber, name, accountType, balance);
        System.out.print(info);
    }

    public String toString(){
        String info = """
                Account Number: %s
                Full Name: %s
                Account Type: %s
                Account Balance: $%.2f
                """.formatted(accountNumber, name, accountType, balance);
        return info;
    }

}
