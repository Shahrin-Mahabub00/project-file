public class Account{
	int accountNumber;
	String accountHolderName;
	double balance;
	// set methods
	public void setAccountNumber(int aN){
		this.accountNumber = aN;
	}
	public void setAccountHolderName(String aH){
		this.accountHolderName = aH;
	}
	public void setBalance(double b){
		this.balance = b;
	}
	//get methods
	public int getAccountNumber(){
		return accountNumber;
	}
	public String getAccountHolderName(){
		return accountHolderName;sss
	}
	public double getBalance(){
		return balance;
	}
	void showDetails(){
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Holder Number: " + accountHolderName);
		System.out.println("Balance: " + balance);
	}	
	
	public static void main(String[] args){
		Account a1 = new Account();
		a1.setAccountNumber(222);
		a1.setAccountHolderName("sama");
		a1.setBalance(4563.44);
		a1.showDetails();
		
}