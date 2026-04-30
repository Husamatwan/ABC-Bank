

	import java.util.ArrayList;

	public class Bank {
	    private ArrayList<Account> accounts;

	    public Bank() {
	        accounts = new ArrayList<>();
	    }

	    public void addAccount(Account account) {
	        accounts.add(account);
	        System.out.println("Account added: " + account);
	    }

	    public void displayAccounts() {
	        for (Account account : accounts) {
	            System.out.println(account);
	        }
	    }

	    // Other methods like closeAccount, viewAccountDetails, modifyAccountDetails, addAmount, withdrawAmount
	    // Here we use simple print statements for this phase

	    public void closeAccount(int accountId) {
	        System.out.println("Closing account with ID: " + accountId);
	    }

	    public void viewAccountDetails(int accountId) {
	        System.out.println("Viewing details for account ID: " + accountId);
	    }

	    public void modifyAccountDetails(int accountId) {
	        System.out.println("Modifying account with ID: " + accountId);
	    }

	    public void addAmount(int accountId, double amount) {
	        System.out.println("Adding amount: " + amount + " to account ID: " + accountId);
	    }

	    public void withdrawAmount(int accountId, double amount) {
	        System.out.println("Withdrawing amount: " + amount + " from account ID: " + accountId);
	    }

	    public void uploadDataFile() {
	        System.out.println("Uploading account data from file...");
	    }

	    public void updateDataFile() {
	        System.out.println("Updating account data to file...");
	    }
	}


