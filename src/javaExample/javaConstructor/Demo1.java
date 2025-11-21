package javaExample.javaConstructor;

public class Demo1 {
	
	private int x,y;
	
	 Demo1(){
		x=5;
		y=6;
		
	}

	
	Demo1(int a,int b){
		
		x=a;
		y=b;
		
	}
	
	void display() {
		
		System.out.println(x);
		System.out.println(y);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Demo1 d1=new Demo1();
		d1.display();
		
		Demo1 d2=new Demo1(10,12);
		d2.display();
		
		
	}

}
