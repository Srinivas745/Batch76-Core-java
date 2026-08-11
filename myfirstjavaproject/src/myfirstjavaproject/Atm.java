package myfirstjavaproject;

public class Atm {
	static String bankName = "canara";
	int accountNumber;
	int balance;
	int amount;

	void deposit() {
		balance = balance + 500;
	}

	void withdraw() {
		balance = balance - 200;
	}

	void checkBalance() {
		System.out.println("bankName:" + bankName);
		System.out.println("accountNumber:" + accountNumber);
		System.out.println("balance:" + balance);
	}

	public static void main(String[] args) {
		Atm acc1 = new Atm();
		acc1.accountNumber = 231;

		acc1.balance = 5000;
		acc1.deposit();
		acc1.withdraw();
		acc1.checkBalance();
		//2nd account holder
		Atm acc2=new Atm();
		acc2.balance=500;
		acc2.deposit();
		acc2.withdraw();
		acc2.checkBalance();
	}

}
