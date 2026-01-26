package bankAccountApp;

public interface DetermineBaseInterestRate {

    default double getBaseRate(){
        return 2.5;
    }
}