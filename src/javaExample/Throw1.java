package javaExample;

import java.util.Scanner;

class Sun1{
	
	int cb=5000,wb;
	
	 Sun1(int a) {
		int wb=a;
		try {
			if(cb < wb) {
			
			Exception e1=new Exception();
			throw e1;}
			
			cb=cb-wb;
			System.out.println("Trsansaction successful");
			System.out.println("Current balanece="+cb);
		}
		
		catch (Exception e1) {
		System.out.println("Insufficient balance");
		System.out.println("Available balence is="+cb);
		}
		
		
	}
	
	
}
public class Throw1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s1 =new Scanner(System.in);
		System.out.println("Enter your withdrawal amount=");
		int wb=s1.nextInt();
		Sun1 f1=new Sun1(wb);
	
		

	}

}
