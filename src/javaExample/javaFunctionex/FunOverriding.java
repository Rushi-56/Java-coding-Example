package javaExample.javaFunctionex;


class And{
     
	void fun1() {
		
		System.out.println("fun A runs");
	}
	
}
  
class Bad extends And{
	 void fun1() {
		 System.out.println("fun B runs");
	 }
}


public class FunOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bad b1=  new Bad();
		b1.fun1();
		

	}

}
