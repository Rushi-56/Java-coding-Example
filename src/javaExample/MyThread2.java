package javaExample;

class Process4 implements Runnable{
	
	public void run()
	{
		int i;
		for(i=0;i<=10;i++) {
			System.out.println("process one="+" "+i);
		}
	}
}

class Process5 implements Runnable{
	
	public void run()
	{
		int i;
		for(i=0;i<=10;i++) {
			System.out.println("process two="+" "+i);
		}
	}
}

class Process3 implements Runnable{
	
	public void run()
	{
		int i;
		for(i=0;i<=10;i++) {
			System.out.println("process three="+" "+i);
		}
	}
}

public class MyThread2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Process4 p1=new Process4();
		Process5 p2=new Process5();
		Process3 p3=new Process3();
		
		Thread t1=new Thread(p1);
		Thread t2=new Thread(p2);
		Thread t3=new Thread(p3);
		
		t1.start();
		t2.start();
		t3.start();		

	}

}
