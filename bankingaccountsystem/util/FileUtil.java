package util;

import model.BankAccount;
import java.io.*;
import java.util.List;

public class FileUtil {

    private static final String FILE_NAME = "accounts.txt";

    public static void saveAccounts(List<BankAccount> accounts) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (BankAccount acc : accounts) {
                bw.write(acc.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving account data");
        }
    }

    public static void loadAccounts(List<BankAccount> accounts) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                accounts.add(new BankAccount(
                        Integer.parseInt(data[0]),
                        data[1],
                        Double.parseDouble(data[2])
                ));
            }
        } catch (IOException e) {
            System.out.println("No previous account data found");
        }
    }
}
