package javaExample.AbstractEx;


//First Interface
interface Camera {
 void takePhoto();
 void recordVideo();
}

//Second Interface
interface MusicPlayer {
 void playMusic();
 void stopMusic();
}

//Class implementing multiple interfaces
class SmartPhone implements Camera, MusicPlayer {

 // Implement methods from both interfaces
 public void takePhoto() {
     System.out.println("📸 Taking a photo...");
 }

 public void recordVideo() {
     System.out.println("🎥 Recording video...");
 }

 public void playMusic() {
     System.out.println("🎵 Music playing...");
 }

 public void stopMusic() {
     System.out.println("⏹ Music stopped.");
 }
}

//Main class


public class Interf1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 SmartPhone sp = new SmartPhone();

	     sp.takePhoto();
	     sp.recordVideo();
	     sp.playMusic();
	     sp.stopMusic();
	 }

	}

