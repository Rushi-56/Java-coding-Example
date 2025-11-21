package javaExample;

class Student10 {
    Student10() {
        this(101, "Rushikesh");  // calling parameterized constructor
        System.out.println("Default constructor called");
    }

    Student10(int id, String name) {
        System.out.println("Parameterized constructor: ID=" + id + ", Name=" + name);
    }
}

public class This4 {
    public static void main(String[] args) {
        new Student10();  // will call both constructors
    }
}

