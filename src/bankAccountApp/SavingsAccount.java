package bankAccountApp;

import java.util.Random;

public class SavingsAccount extends BankAccount implements DetermineBaseInterestRate {

    private int safetyDepositId;
    private int safetyDepositPin;
    private static Random random = new Random();
    private static int BOX_ID = 1000;

    public SavingsAccount(String name, String SSN, String accountType,
                          double initialDeposit) {
        super(name, SSN, accountType, initialDeposit);
        generateSafetyDepositBoxId();
        generateSafetyDepositBoxPin();
    }

    private void generateSafetyDepositBoxId(){
        this.safetyDepositId = BOX_ID++;
    }

    private void generateSafetyDepositBoxPin(){
        this.safetyDepositPin = random.nextInt(1000,9999);
    }

    public int getSafetyDepositId() {
        return safetyDepositId;
    }

    public void setSafetyDepositId(int safetyDepositId) {
        if(safetyDepositId>=100 && safetyDepositId<=999){
            this.safetyDepositId = safetyDepositId;
        }
        else{
            System.out.println("Invalid safety deposit box id!");
        }

    }

    public int getSafetyDepositPin() {
        return safetyDepositPin;
    }

    public void setSafetyDepositPin(int safetyDepositPin) {
        if(safetyDepositId>=1000 && safetyDepositId<=9999){
            this.safetyDepositPin = safetyDepositPin;
        }
        else{
            System.out.println("Invalid safety deposit box pin code!");
        }
    }

    @Override
    public void showInfo() {
        super.showInfo();
        String info = """
                Safety Deposit Box Id: %d
                Interest Rate: %.2f %%
                """.formatted(safetyDepositId, getBaseRate()*0.75);
        System.out.println(info);
    }

    @Override
    public String toString(){
        String general = super.toString();
        String info = """
                Safety Deposit Box Id: %d
                Interest Rate: %.2f %%
                """.formatted(safetyDepositId, getBaseRate()*0.75);
        return general+"\n"+info;
    }
}
