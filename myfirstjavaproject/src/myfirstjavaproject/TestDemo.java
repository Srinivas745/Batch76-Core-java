package myfirstjavaproject;

public class TestDemo {
	static void method1() {
		method2();
		int a = 20;
		int b = 40;
		System.out.println(a * b);

	}

	static void method2() {
		TestDemo t = new TestDemo();
		t.method3();
		int a = 50;
		int b = 5;
		System.out.println(a/b);
		
	}
	void method3() {
		method4();
		int a = 10;
		int b = 20;
		System.out.println(a + b);
	}

	void method4() {
		int a = 30;
		int b = 40;
		System.out.println(a - b);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		method1();

	}

}
