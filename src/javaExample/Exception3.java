package javaExample;



public class Exception3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]=new int[4];
		System.out.println("A");
		a[0]=41;
		a[1]=42;
		a[2]=43;
		a[3]=44;
		try {
			a[4]=45;
			
		}
		catch (ArrayIndexOutOfBoundsException e1) {
			// TODO: handle exception
			System.out.println(e1.getMessage());
		}
		finally {
			System.out.println("program end");
		}

	}

}
