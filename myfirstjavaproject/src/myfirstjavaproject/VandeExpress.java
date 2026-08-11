package myfirstjavaproject;

public class VandeExpress {
	String passengerName;
	int age;
	String source;
	String destination;
	int numberOfTickets;
	int totalTicketsBought;
	int totalAmount;
	int amount;
	static int price =500;
	static {
		System.out.println("Welcome to Vande Express thank you for choosing us:");
	}
	void bookTicket() {
		 int amount = numberOfTickets * price;
		
		 totalTicketsBought = totalTicketsBought + numberOfTickets;
		 totalAmount = totalAmount + amount;
		 System.out.println("Your ticket is successfully is Booked");
		 
	}
	void displayBookingDetails() {
		System.out.println("PassengerName :"+ passengerName);
		System.out.println("Age :"+age);
		System.out.println("Source :"+source +"to:" +"destination :"+destination);
		System.out.println("NumberOfTickets :" +numberOfTickets);
		System.out.println("Amount :" +amount);
		System.out.println("price :" +price);
		
	}
	 void ticketCounter() {
		System.out.println("totalTicketsBooked :"+totalTicketsBought);
		System.out.println("totalamountcollected :"+totalAmount);
		
	}
	public static void main(String[] args) {
		VandeExpress t1 = new VandeExpress();
		t1.passengerName ="srinu";
		t1.age=5;
		t1.source="hyd";
		t1.destination="ammerpet";
		System.out.println(price);
		t1.numberOfTickets=5;
		t1.bookTicket();
		t1.displayBookingDetails();
		
		t1.ticketCounter();
		



	}

}
