package javaExample.javaConstructor;

class Fun1 {
	private int x;
	Fun1() {
		x = 5;
		System.out.println("Parent constructor: " + x);
	}
}

class Fun2 extends Fun1 {
	Fun2() {
		super();  // ✅ must be the first statement
		System.out.println("Child constructor: " + 5);
	}
}

public class Demo5 {
	public static void main(String[] args) {
		Fun2 f1 = new Fun2();
	}
}
