package bankAccountApp;

import java.util.Random;

public class CheckingAccount extends BankAccount implements DetermineBaseInterestRate {


    private String debitCardNumber;
    private int debitCardPin;
    private static Random random = new Random();
    private static long DEBIT_CARD_FIRST = 10;
    private static int DEBIT_CARD_SECOND = 1000000000;

    public CheckingAccount(String name, String SSN, String accountType, double initialDeposit) {
        super(name, SSN, accountType, initialDeposit);
        generateDebitCardNumber();
        generateDebitCardPinCode();
    }

    private void generateDebitCardNumber(){
        this.debitCardNumber = DEBIT_CARD_FIRST+DEBIT_CARD_SECOND+"";
        if(DEBIT_CARD_FIRST != 99) DEBIT_CARD_FIRST++;
        else DEBIT_CARD_SECOND++;
    }

    private void generateDebitCardPinCode(){
        this.debitCardPin = random.nextInt(1000,9999);
    }

    @Override
    public void showInfo() {
        super.showInfo();
        String info = """
                Debit Card Number: %s
                Interest Rate: %.2f %%
                """.formatted(debitCardNumber, getBaseRate()*0.15);
        System.out.println(info);
    }

    @Override
    public String toString(){
        String general = super.toString();
        String info = """
                Debit Card Number: %s
                Interest Rate: %.2f %%
                """.formatted(debitCardNumber, getBaseRate()*0.15);
        return general+"\n"+info;
    }

}
