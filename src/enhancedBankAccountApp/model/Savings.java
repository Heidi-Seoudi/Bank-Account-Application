package enhancedBankAccountApp.model;

import java.util.Random;

public class Savings extends Account{

    private int safetyDepositId;
    private int safetyDepositPin;
    private static Random random = new Random();
    private static int BOX_ID = 1000;

    public Savings(String name, String SSN, double initialDeposit){
        super(name,SSN,initialDeposit);
        accountNumber = "1"+accountNumber;
        this.safetyDepositId = BOX_ID++;
        this.safetyDepositPin = random.nextInt(1000,9999);;
    }

    @Override
    public void setRate() {
        rate = getBaseRate()-0.25;
    }

    public int getSafetyDepositId(int pin) {
        if(pin == safetyDepositPin) return safetyDepositId;
        else return -1;
    }

    public void changeSafetyDepositId(int pin, int safetyDepositId) {
        if(safetyDepositId>=100 && safetyDepositId<=999 && pin==safetyDepositPin){
            this.safetyDepositId = safetyDepositId;
        }
        else{
            System.out.println("Invalid safety deposit box id or Incorrect pin code!");
        }

    }

    public void changeSafetyDepositPin(int oldPin, int newPin) {
        if(oldPin == safetyDepositPin){
            this.safetyDepositPin = newPin;
        }
        else{
            System.out.println("Invalid safety deposit box pin code!");
        }
    }

    @Override
    public void showInfo() {
        super.showInfo();
        String info = """
                Account Type: Savings
                Safety Deposit Box Id: %d
                Safety Deposit Box Pin: %d
                """.formatted(safetyDepositId, safetyDepositPin);
        System.out.println(info);
    }

}
