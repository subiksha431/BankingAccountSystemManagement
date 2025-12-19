import model.BankAccount;
import service.BankService;
import util.FileUtil;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        FileUtil.loadAccounts(service.getAccounts());

        int choice;

        do {
            System.out.println("\n--- Banking Account System ---");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();

                    service.addAccount(new BankAccount(accNo, name, bal));
                    break;

                case 2:
                    service.viewAccounts();
                    break;

                case 3:
                    FileUtil.saveAccounts(service.getAccounts());
                    System.out.println("Exiting Banking System...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 3);
    }
}
