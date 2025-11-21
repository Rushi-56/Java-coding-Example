package javaExample;

class Book{
	 Book(){
		 System.out.println("this is parent book class");
	 }
	
}
class Notebook extends Book{
	
	Notebook(){
		super();
		System.out.println("this is child class ");
	}
}

public class Sup1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Notebook n1=new Notebook();

	}

}
