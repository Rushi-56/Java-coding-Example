package javaExample;


class Animal {
	
	int x,y;
	Animal(int x,int y){
		this.x=x;
		this.y=y;
		
	System.out.println(this.x);
	System.out.println(this.y);
	}
}
	
class Trees extends Animal {
		
		int x=40,y=80;
		
		Trees()
		{
			super(10,12);
			System.out.println(x);
			System.out.println(y);
			
			
		}
	
}
public class This1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Trees t1=new Trees();
		

	}}



