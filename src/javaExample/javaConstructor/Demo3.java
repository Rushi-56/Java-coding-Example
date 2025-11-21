package javaExample.javaConstructor;

class Samsung {
	
	Samsung(){
		
		System.out.println("  sound add");
	}
}


class Iphone extends Samsung{
	
	Iphone(){
		super();
		System.out.println("camera add");
	}

}


public class Demo3 {

	public static void main(String[] args) {
		
   
		Iphone i1=new Iphone();
	}

}
