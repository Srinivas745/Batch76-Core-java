package myfirstjavaproject;

public class Garbage1 {
	static void display() {
		//out of scope
		System.out.println("out of scope:");
		Garbage1 s3 = new Garbage1();
	}

	public static void main(String[] args) {
		System.out.println("garbage collection");
		// nullifying the object
		Garbage1 obj1 = new Garbage1();
		obj1 = null;
		System.gc();
		//Reassigning the object
		Garbage1 s1 = new Garbage1();
		Garbage1 s2 = new Garbage1();
		s1 = s2;
		
		
		

	}

}
