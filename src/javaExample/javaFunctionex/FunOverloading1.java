package javaExample.javaFunctionex;

class Calculator{
	
	void add() {
		System.out.println("no number to be add");
		
	}
	void add(int a,int b) {
		System.out.println("additionn of two number is="+(a+b));
		
	}
	
	void add(int a,int b ,int c) {
		System.out.println("addition of three number is ="+(a+b+c));
	}
}



public class FunOverloading1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator C=new Calculator();
		C.add();
		C.add(5,13);
		C.add(6,9,15);

	}

}
