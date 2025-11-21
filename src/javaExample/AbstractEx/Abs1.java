package javaExample.AbstractEx;


abstract class Demo1{
	
	int x=5,y=6;
	 void add() {
		 System.out.println("addition is ="+(x+y)); 
	 }
}
class Demo2 extends Demo1{
	void fun1() {
	System.out.println("hello");
}
}
public class Abs1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo2 d1=new Demo2();
		d1.add();
		d1.fun1();

	}

}
