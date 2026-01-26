package enhancedBankAccountApp.view;

import enhancedBankAccountApp.model.Account;
import enhancedBankAccountApp.model.Checking;
import enhancedBankAccountApp.model.Savings;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankAccountDataInput {

    public static Map<String, Account> readAndDisplayFile(String fileName){
        Map<String, Account> accounts = new HashMap<>();
        try {
            List<String> lines = Files.readAllLines(Paths.get(fileName));
            for (String line : lines) {
                Account account;
                String[] info = line.split(",");
                if(info[2].equals("Savings")){
                    account = new Savings(info[0], info[1],
                            Double.parseDouble(info[3]));
                }
                else{
                    account = new Checking(info[0], info[1],
                            Double.parseDouble(info[3]));
                }
                accounts.put(account.getAccountNumber(), account);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("%25s".formatted("Accounts Details"));
        System.out.println("=======================================");
        accounts.forEach((k,v) -> v.showInfo());

        return accounts;
    }

}
