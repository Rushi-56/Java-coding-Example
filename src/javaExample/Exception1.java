package javaExample;

public class Exception1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("A");
		
		int x,y,z;
		x=5;
		y=0;
		try{
			z=x/y;
			System.out.println(z);
		}
		catch(Exception e1){
			System.out.println(e1.getMessage());
		}
		System.out.println("b");
	

	}

}
