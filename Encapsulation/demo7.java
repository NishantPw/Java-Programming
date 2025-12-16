/**
 * demo7
 */
class student {
    private int age;
    private String name;

    student() {
        System.out.println("Default constructor is called");
        name = "mayur";
        age = 23;
    }

    student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    void disp() {
        System.out.println(age);
        System.out.println(name);
    }
}

public class demo7 {

    public static void main(String[] args) {
        student ob = new student();
        ob.disp();
        student ob1 = new student(24, "Chetan");
        ob1.disp();
    }
}