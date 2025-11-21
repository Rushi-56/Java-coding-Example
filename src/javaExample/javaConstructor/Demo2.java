package javaExample.javaConstructor;

class Ratan{
	
	Ratan(){
		System.out.println("parents");
	}
	
}

class Rushi extends Ratan{
	
	Rushi(){
		System.out.println("child");
	}
}

class Demo2{
	
	public static void main(String args[] ){
		
		Rushi r1= new Rushi();
		
}}
