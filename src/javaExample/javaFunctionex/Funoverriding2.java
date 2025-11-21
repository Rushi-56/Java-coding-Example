package javaExample.javaFunctionex;


class Parents{
	
	void greet() {
		System.out.println("hello from parents");
	}
}

class Chid extends Parents{
	
	void greet() {
		super.greet();
		System.out.println("hello from chid");
	}
}

public class Funoverriding2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Chid c1=new Chid();
		c1.greet();
		

	}

}
