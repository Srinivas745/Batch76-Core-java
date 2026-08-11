package myfirstjavaproject;

public class Bank {
	String accountHolder;
	int balance;
	static int accountNumber=123;
	static String ifsc;
	String branchName;
	void show() {
		accountNumber=accountNumber+1;
	}
	void show1() {
		System.out.println("accountHolder "+accountHolder);
	}
	
	

	public static void main(String[] args) {
		Bank t = new Bank();
		t.accountHolder="srinu";
		t.balance=5000;
		t.ifsc="abcd";
		t.branchName="canara";
		System.out.println(ac
				); 
		
		
		
		
	}

}
