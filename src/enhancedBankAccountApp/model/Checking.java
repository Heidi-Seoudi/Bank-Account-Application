package enhancedBankAccountApp.model;

import java.util.Random;

public class Checking extends Account{

    private String debitCardNumber;
    private int debitCardPin;
    private static Random random = new Random();
    private static long DEBIT_CARD_FIRST = 10;
    private static int DEBIT_CARD_SECOND = 1000000000;

    public Checking(String name, String SSN, double initialDeposit) {
        super(name, SSN, initialDeposit);
        accountNumber = "2"+accountNumber;
        this.debitCardNumber = generateDebitCardNumber();
        this.debitCardPin = random.nextInt(1000,9999);
    }

    @Override
    public void setRate() {
        rate = getBaseRate()*0.15;
    }

    private String generateDebitCardNumber(){
        String debitCardNumber = DEBIT_CARD_FIRST+DEBIT_CARD_SECOND+"";
        if(DEBIT_CARD_FIRST != 99) DEBIT_CARD_FIRST++;
        else DEBIT_CARD_SECOND++;
        return debitCardNumber;
    }

    public void changePin(int oldPin, int newPin) {
        if(oldPin == debitCardPin){
            this.debitCardPin = newPin;
        }
        else{
            System.out.println("Pin Code Mismatch, Unauthorized!");
        }

    }

    public String getDebitCardNumber(int pin) {
        if(pin == debitCardPin) return debitCardNumber;
        else{
            return "";
        }
    }

    @Override
    public void showInfo() {
        super.showInfo();
        String info = """
                Account Type: Checking
                Debit Card Number: %s
                Debit Card Pin Code: %d
                """.formatted(debitCardNumber, debitCardPin);
        System.out.println(info);
    }
}
