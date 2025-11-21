package javaExample.javaConstructor;


class Samsung1 {
	
	Samsung1(String s1){
		
		System.out.println(s1+ "  sound add");
	}
}


class Iphone1 extends Samsung1{
	
	Iphone1(){
		super("screen add");
		System.out.println("camera add");
	}

}

public class Demo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Iphone1 i1=new Iphone1();

	}

}
