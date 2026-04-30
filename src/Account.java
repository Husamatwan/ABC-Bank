
public class Account {
	
	    private int accountId;
	    private String holderName;
	    private long phoneNumber;
	    private char accountType;
	    private double balance;

	    public Account(int accountId, String holderName, long phoneNumber, char accountType, double balance) {
	        this.accountId = accountId;
	        this.holderName = holderName;
	        this.phoneNumber = phoneNumber;
	        this.accountType = accountType;
	        this.balance = balance;
	    }

	    
	    public int getAccountId() { return accountId; }
	    public String getHolderName() { return holderName; }
	    public long getPhoneNumber() { return phoneNumber; }
	    public char getAccountType() { return accountType; }
	    public double getBalance() { return balance; }

	    public void setBalance(double balance) { this.balance = balance; }

	    public String toString() {
	        return "Account ID: " + accountId + ", Holder Name: " + holderName +
	               ", Phone Number: " + phoneNumber + ", Account Type: " + accountType +
	               ", Balance: " + balance;
	    }
	}


