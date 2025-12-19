package service;

import model.BankAccount;
import java.util.ArrayList;
import java.util.List;

public class BankService {

    private List<BankAccount> accounts = new ArrayList<>();

    public void addAccount(BankAccount account) {
        accounts.add(account);
        System.out.println("Account created successfully");
    }

    public void viewAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found");
            return;
        }

        for (BankAccount acc : accounts) {
            System.out.println(
                "Acc No: " + acc.getAccountNumber() +
                " Name: " + acc.getAccountHolder() +
                " Balance: " + acc.getBalance()
            );
        }
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }
}
