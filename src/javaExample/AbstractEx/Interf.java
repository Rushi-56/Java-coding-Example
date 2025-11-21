package javaExample.AbstractEx;

interface Game {
    int x = 5;  // automatically public, static, and final

    void f1();  // implicitly public and abstract

    static void f2() {  // static method in interface
        System.out.println("hello from static abstract function");
    }
}

class Video implements Game {
    public void f1() {  // must be public
        System.out.println("it makes abstract function override");
    }
}

public class Interf {
    public static void main(String[] args) {
        Video v1 = new Video();
        v1.f1();   // calls overridden method
        Game.f2(); // ✅ static method must be called using interface name
    }
}
