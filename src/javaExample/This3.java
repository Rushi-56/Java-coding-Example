package javaExample;



class Demo5 {
    void display() {
        System.out.println("Display method called");
    }

    void show() {
        System.out.println("Show method called");
        this.display(); // calls display() using this
    }
}

public class This3{
    public static void main(String[] args) {
        Demo5 d = new Demo5();
        d.show();
    }
}

