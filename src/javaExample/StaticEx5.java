package javaExample;

public class StaticEx5 {

	private int x;
	private static int y;
	
	
	void fun1() {
		x=70;
		System.out.println(x);
	}
	
	static void fun2() {
		y=80;
		System.out.println(y);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StaticEx5 s1=new StaticEx5();
		s1.fun1();
		s1.fun2();
		StaticEx5.fun2();
		}

}
