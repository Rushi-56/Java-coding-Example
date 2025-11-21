package javaExample.AbstractEx;

abstract class Demo {

    int x, y;

    void fun1() {
        x = 5;
        y = 8;
        System.out.println(x + " " + y);
    }

    abstract void fun2();  // ✅ Must end with a semicolon
}

class Demo3 extends Demo {

    // ✅ Implementation of abstract method
    void fun2() {
        System.out.println("This is fun2() from Demo3");
    }
}

public class Abs2 {

    public static void main(String[] args) {
        Demo3 d1 = new Demo3();
        d1.fun1();  // Calls concrete method from abstract class
        d1.fun2();  // Calls overridden abstract method
    }
}
