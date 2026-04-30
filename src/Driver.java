import java.util.Scanner;

public class Driver {
    private static Bank bank = new Bank();

    public static void main(String[] args) {
        bank.uploadDataFile(); // For now, just a print statement
        displayMainMenu();
    }

    public static void displayMainMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Please Select an Operation (1-8):");
            System.out.println("1- Add Account");
            System.out.println("2- View All Accounts");
            System.out.println("3- Add Amount");
            System.out.println("4- Withdraw Amount");
            System.out.println("5- View Account Details");
            System.out.println("6- Modify Account");
            System.out.println("7- Close an Account");
            System.out.println("8- Exit");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    bank.addAccount(new Account(1234, "John Doe", 9876543210L, 's', 1000.0));
                    break;
                case 2:
                    bank.displayAccounts();
                    break;
                case 3:
                    bank.addAmount(1234, 500.0);
                    break;
                case 4:
                    bank.withdrawAmount(1234, 200.0);
                    break;
                case 5:
                    bank.viewAccountDetails(1234);
                    break;
                case 6:
                    bank.modifyAccountDetails(1234);
                    break;
                case 7:
                    bank.closeAccount(1234);
                    break;
                case 8:
                    bank.updateDataFile();
                    System.out.println("Exiting the system...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please select again.");
            }
        }
    }
}
