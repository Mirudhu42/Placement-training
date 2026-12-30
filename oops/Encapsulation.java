package oops;
class BankAccount{
	private double balance;
	public void deposit(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("Amount deposited");
		}else {
			System.out.println("Invalid");
		}
	}
	public void withdraw(double amount) {
		if(amount>0&&amount<=balance) {
			balance=balance-amount;
			System.out.println("Withdraw successful");
		}else {
			System.out.println("Insufficient balance");
		}
	}
	public double getbalance() {
		return balance;
	}
}

public class Encapsulation {
	public static void main(String[] args) {
		BankAccount b = new BankAccount();
		b.deposit(5000);
		b.withdraw(2000);
		System.out.println(b.getbalance());
	}
}
