package javaExample;

class Student {
    int rollno;
    String name;

    Student(int rollno, String name) {
        this.rollno = rollno; // refers to instance variable
        this.name = name;     // distinguishes from local variable
    }

    void show() {
        System.out.println("Roll No: " + rollno + ", Name: " + name);
    }
}

public class This2 {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Rushikesh");
        s1.show();
    }
}


