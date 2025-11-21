package javaExample;


class Fun1{
	Fun1(){
		System.out.println("this is parents constructor");
	}
	
	void Fun2() {
		System.out.println("this is parents method");
	}
}
class Fun2 extends Fun1{
	
	Fun2(){
		super.Fun2();
		System.out.println("this is chid constructor");
	}
	
}

public class Sup3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Fun2 a=new Fun2();
		

	}

}
