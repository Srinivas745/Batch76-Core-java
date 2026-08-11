package myfirstjavaproject;

public class Pencils {
	//total amount,pencil cost,noofpencilsbuy,remainingamount division,total cost-amount spend
	static int amount=100;
	static int cost=7;
	static int noOfBuy=(amount/cost);
	
	
	
	static int remainingAmount = amount - (noOfBuy*cost);

	public static void main(String[] args) {

     System.out.println("amount :" +amount);
     System.out.println("cost :" +cost);
     System.out.println("noOfBuy :" +noOfBuy);
     System.out.println("remainingAmount :" +remainingAmount);
	}

}
