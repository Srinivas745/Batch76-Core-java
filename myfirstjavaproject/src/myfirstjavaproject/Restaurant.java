package myfirstjavaproject;

public class Restaurant {
	int tableNumber;
	int seats;
	String reserved;
	static String restaurantName;

	void reserveTable() {
		reserved = "true";
	}

	void cancelReservation() {
		reserved = "false";
	}
	static void changeRestaurantNmae() {
		restaurantName = "military";
	}

	void displayTableDetails() {
		System.out.println("restaurantName:" + restaurantName);
		System.out.println("tableNumber :" + tableNumber);
		System.out.println("seats :" + seats);
		System.out.println("reserved:" + reserved);
		System.out.println();

	}

	public static void main(String[] args) {
		restaurantName = "babai hotel";

		Restaurant t1 = new Restaurant();
		t1.tableNumber = 1;
		t1.seats = 5;
		t1.reserved = "yes";
		t1.reserveTable();
		t1.displayTableDetails();
		

		Restaurant t2 = new Restaurant();
		t2.tableNumber = 2;
		t2.seats = 6;
		t2.reserved = "no";
		t2.cancelReservation();
		t2.displayTableDetails();
		
		Restaurant.changeRestaurantNmae();
		t1.cancelReservation();
		t1.displayTableDetails();
		
		Restaurant.changeRestaurantNmae();
		t2.reserveTable();
		t2.displayTableDetails();
		
	}

}
