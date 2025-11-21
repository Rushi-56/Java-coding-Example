package javaExample;

class Process1 extends Thread{
	
	public void run()
	{
		int i;
		for(i=1;i<=10;i++) {
			System.out.println("process one"+" "+i);
		}
	}
}

class Process2 extends Thread{
	
	public void run()
	{
		int i;
		for(i=1;i<=10;i++) {
			System.out.println("process two"+" "+i);
		}
	}
}

public class MyThread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Process1 p1=new Process1();
		Process2 p2=new Process2();
		p1.start();
		p2.start();
		

	}

}
