package javaExample.javaFunctionex;


class A{
	
	void fun1(){
		System.out.println("123");
	}
    void fun1(int x) {
    	System.out.println("456");
    }
}


class B extends A{
	
	void fun1(int x,int y) {
		super.fun1(x);
		System.out.println("789");
	}
	
}

public class FunctionOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B a1=new B();
		a1.fun1(5,10);
       
	}

}
