package enhancedBankAccountApp.model;

public interface IBaseRate {

    default double getBaseRate(){
        return 2.5;
    }


}
