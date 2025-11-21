package javaExample;


class Memory{
	
	Memory(String s2){
		System.out.println(s2+"  "+ "Play song");
		
	}
}

class Spotify extends Memory{
	
  Spotify(){
	  super("har har mahadev");
	  System.out.println("jai  humuman ");
  }
}
public class Sup2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Spotify s1=new Spotify();

	}

}
