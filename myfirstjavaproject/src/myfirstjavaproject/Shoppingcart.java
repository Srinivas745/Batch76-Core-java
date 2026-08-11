package myfirstjavaproject;

public class Shoppingcart {
	String item1;
	String item2;
	String item3;
	double totalAmount;
	String orderPlaced;
	static String websitename;
	boolean orderStatus;
	void additem() {
		
	}
	void placeOrder() {
		boolean orderPlaced = true;
		
	}
	void displaycart() {
		System.out.println("websitename :"+ websitename);
		System.out.println("items :"+ items);
		System.out.println("totalAmount :"+ totalAmount); 
		System.out.println("orderStatus :"+ orderStatus); 
		System.out.println();
		
	}
	static void changeWebsite() {
		websitename = "KFC";
	}
	static void displayWebsite() {
		System.out.println(websitename);
	}
	

	public static void main(String[] args) {
		String websitename = "pizzahut";
	    Shoppingcart s1 = new Shoppingcart();
	    
		
	}

}
