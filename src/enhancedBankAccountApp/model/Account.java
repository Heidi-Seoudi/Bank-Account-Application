package enhancedBankAccountApp.model;

import java.util.Random;

public abstract class Account implements IBaseRate{

    private String name;
    private String SSN;
    protected String accountNumber;
    private double balance;
    protected double rate;
    private static int UNIQUE_ID = 10000;
    private static Random random = new Random();

    public Account(String name, String SSN, double initialDeposit) {
        this.name = name;
        this.SSN = SSN;
        this.balance = initialDeposit;
        this.accountNumber = generateAccountNumber();
        setRate();
    }

    public abstract void setRate();

    private String generateAccountNumber() {
        String accountNumber =
                SSN.substring(SSN.length()-2)
                        + UNIQUE_ID + random.nextInt(100,1000);
        UNIQUE_ID++;
        return accountNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRate() {
        return rate;
    }

    public void compound(){
        double accruedInterest = balance*(rate/100);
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

    public boolean transfer(Account receiver, double amount){

        System.out.println("Transferring $"+amount+" from "+name+"'s account to "+receiver.getName()+"'s account...");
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
                Account Balance: $%.2f
                Interest Rate: %.2f %%
                """.formatted(accountNumber, name, balance, rate);
        System.out.print(info);
    }
}
