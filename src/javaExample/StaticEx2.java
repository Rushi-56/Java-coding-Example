package javaExample;

public class StaticEx2 {
	
	private static int x;
	void fun1() {
		x=25;
		System.out.println(x);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StaticEx2 s1= new StaticEx2();
		s1.fun1();
		

	}

}
