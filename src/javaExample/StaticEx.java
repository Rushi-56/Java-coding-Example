package javaExample;

public class StaticEx {
	
	int x;
	int y;
	static int z;
	

	public static void main(String[] args) {
		
		
		StaticEx e1= new StaticEx();
		e1.x=5;
		e1.y=8;
		e1.z=6;
		StaticEx.z=13;
		
		StaticEx e2= new StaticEx();
		
		e2.x=55;
		e2.y=19;
		e2.z=30;
		
		StaticEx.z=15;
		
		
		System.out.println(e1.x);
		System.out.println(e1.y);
		System.out.println(e1.z);
		System.out.println(e2.x);
		System.out.println(e2.y);
		System.out.println(e2.z);
		
		
		// TODO Auto-generated method stub

	}

}
