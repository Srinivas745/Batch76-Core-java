package myfirstjavaproject;

public class Test {
	static void method1() {
		method2();
		System.out.println("method1 called:");
	}
	static void method2() {
		Test t=new Test();
		t.method3();
		System.out.println("method2 called:");
	}
	void method3() {
		method4();
		System.out.println("method3 called");
	}
	void method4() {
		System.out.println("method4 called");
	}
	public static void main(String[] args) {
		method1();
		

	}

}
