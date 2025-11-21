package javaExample.javaConstructor;

public class Demo {
	private int x,y;
	

	
	 Demo() {
		
		x=5;
		y=6;
		
	}
	
	void display() {
		System.out.println(x);
		System.out.println(y);
	}
	
	public static void main (String args[])
	{
		Demo d1=new Demo();
		d1.display();
		
	}

}
