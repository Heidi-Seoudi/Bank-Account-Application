package bankAccountApp;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankAccountDataInput {

    public static Map<String, BankAccount> readAndDisplayFile(String fileName){
        Map<String, BankAccount> accounts = new HashMap<>();
        try {
            List<String> lines = Files.readAllLines(Paths.get(fileName));
            for (String line : lines) {
                BankAccount account;
                String[] info = line.split(",");
                if(info[2].equals("Savings")){
                    account = new SavingsAccount(info[0], info[1], info[2],
                            Double.parseDouble(info[3]));
                }
                else{
                    account = new CheckingAccount(info[0], info[1], info[2],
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
