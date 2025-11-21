package javaExample;


class Laptop{
	 int x,y;
	
	Laptop(){
		x=5;
		y=6;
		System.out.println("this is parent constructor");
	}
	
	Laptop(String s1){
		System.out.println(s1+"  "+"this is paremitized constructor");
		
	}
	void display() {
		System.out.println(x);
		System.out.println(y);
		
	}
	
	
}


class Pc extends Laptop{
	
	Pc(){super();
		super.display();
		int a=super.x;
		int b=super.y;
		
		System.out.println(10+a);
		System.out.println(15+b);
	}
}
public class Sup4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pc p1=new Pc();
		

	}

}
