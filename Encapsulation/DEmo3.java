class student {
    private String name;
    private int age;

    public student() {

        System.out.println("Default constructor is called");
        name = "mayur";
        age = 21;
    }

    public student(String name) {
        this.name = name;
        age = 23;
    }

    public student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void disp() {
        System.out.println(name);
        System.out.println(age);

    }
}

public class DEmo3 {
    public static void main(String[] args) {
        student s = new student();
        s.disp();
        student s2 = new student("chetan");
        s2.disp();
        student s3 = new student("Rutik", 15);
        s3.disp();

    }
}
