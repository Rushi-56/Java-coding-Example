package javaExample;

public class Exception2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1=null;
		try {
		System.out.println(s1.length());
		}
		catch(NullPointerException e1) {
			System.out.println(e1.getMessage());
			}
		finally {
			System.out.println("program complted");
		}}
}
